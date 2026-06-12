package com.github.houbb.nlp.hanzi.similar.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.houbb.heaven.util.common.ArgUtil;
import com.github.houbb.heaven.util.lang.StringUtil;
import com.github.houbb.nlp.hanzi.similar.api.IHanziData;
import com.github.houbb.nlp.hanzi.similar.api.IHanziSimilar;
import com.github.houbb.nlp.hanzi.similar.api.IHanziSimilarListData;
import com.github.houbb.nlp.hanzi.similar.bs.HanziSimilarBs;
import com.github.houbb.nlp.hanzi.similar.exception.HanziSimilarException;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;

/**
 * HanziSimilar 配置加载器
 * 负责从 JSON 配置文件读取配置并组装 HanziSimilarBs
 *
 * @since 1.4.0
 */
public final class HanziSimilarConfigLoader {

    private HanziSimilarConfigLoader() {
    }

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    /**
     * 从 JSON 文件加载配置
     *
     * @param jsonPath JSON 文件路径（支持 classpath 路径或文件系统路径）
     * @return 配置对象
     */
    public static HanziSimilarJsonConfig loadConfig(String jsonPath) {
        if (StringUtil.isBlank(jsonPath)) {
            throw new HanziSimilarException("jsonPath cannot be blank");
        }

        try (InputStream inputStream = getInputStream(jsonPath)) {
            if (inputStream == null) {
                throw new HanziSimilarException("Cannot find config file: " + jsonPath);
            }
            return OBJECT_MAPPER.readValue(inputStream, HanziSimilarJsonConfig.class);
        } catch (IOException e) {
            throw new HanziSimilarException("Failed to load config from: " + jsonPath, e);
        }
    }

    /**
     * 从 JSON 文件加载配置并应用到 HanziSimilarBs
     *
     * @param bs       HanziSimilarBs 实例
     * @param jsonPath JSON 文件路径
     * @return 配置后的 HanziSimilarBs 实例
     */
    public static HanziSimilarBs applyConfig(HanziSimilarBs bs, String jsonPath) {
        HanziSimilarJsonConfig config = loadConfig(jsonPath);
        return applyConfig(bs, config);
    }

    /**
     * 将配置应用到 HanziSimilarBs
     *
     * @param bs     HanziSimilarBs 实例
     * @param config 配置对象
     * @return 配置后的 HanziSimilarBs 实例
     */
    @SuppressWarnings("unchecked")
    public static HanziSimilarBs applyConfig(HanziSimilarBs bs, HanziSimilarJsonConfig config) {
        ArgUtil.notNull(bs, "HanziSimilarBs");
        ArgUtil.notNull(config, "config");

        if (config.getBihuashu() != null) {
            applyDimensionConfig(bs, "bihuashu", config.getBihuashu());
        }

        if (config.getJiegou() != null) {
            applyDimensionConfig(bs, "jiegou", config.getJiegou());
        }

        if (config.getBushou() != null) {
            applyDimensionConfig(bs, "bushou", config.getBushou());
        }

        if (config.getSijiao() != null) {
            applyDimensionConfig(bs, "sijiao", config.getSijiao());
        }

        if (config.getPinyin() != null) {
            applySimilarConfig(bs, "pinyin", config.getPinyin());
        }

        if (config.getChaizi() != null) {
            applySimilarConfig(bs, "chaizi", config.getChaizi());
        }

        if (config.getHanziSimilar() != null) {
            String similarClass = config.getHanziSimilar().getSimilarClass();
            if (StringUtil.isNotBlank(similarClass)) {
                IHanziSimilar similar = createInstance(similarClass, IHanziSimilar.class);
                bs.hanziSimilar(similar);
            }
        }

        if (config.getUserDefineData() != null) {
            IHanziData<Double> data = (IHanziData<Double>) createDataInstance(config.getUserDefineData());
            if (data != null) {
                bs.userDefineData(data);
            }
        }

        if (config.getHanziSimilarListData() != null) {
            DataConfig dataConfig = config.getHanziSimilarListData();
            String dataClass = dataConfig.getDataClass();
            if (StringUtil.isNotBlank(dataClass)) {
                IHanziSimilarListData listData;
                if (StringUtil.isNotBlank(dataConfig.getDataPath())) {
                    listData = createInstanceWithStringArg(dataClass, IHanziSimilarListData.class, dataConfig.getDataPath());
                } else {
                    listData = createInstance(dataClass, IHanziSimilarListData.class);
                }
                bs.hanziSimilarListData(listData);
            }
        }

        return bs;
    }

    /**
     * 应用维度配置（包含 rate、data、similar）
     */
    @SuppressWarnings("unchecked")
    private static void applyDimensionConfig(HanziSimilarBs bs, String dimension, DimensionConfig config) {
        if (config.getRate() != null) {
            setRate(bs, dimension, config.getRate());
        }

        if (config.getData() != null) {
            IHanziData<?> data = createDataInstance(config.getData());
            if (data != null) {
                setData(bs, dimension, data);
            }
        }

        if (config.getSimilar() != null) {
            String similarClass = config.getSimilar().getSimilarClass();
            if (StringUtil.isNotBlank(similarClass)) {
                IHanziSimilar similar = createInstance(similarClass, IHanziSimilar.class);
                setSimilar(bs, dimension, similar);
            }
            if (config.getSimilar().getRate() != null && config.getRate() == null) {
                setRate(bs, dimension, config.getSimilar().getRate());
            }
        }
    }

    /**
     * 应用相似度配置（包含 rate、similarClass）
     */
    private static void applySimilarConfig(HanziSimilarBs bs, String dimension, SimilarConfig config) {
        if (config.getRate() != null) {
            setRate(bs, dimension, config.getRate());
        }

        if (StringUtil.isNotBlank(config.getSimilarClass())) {
            IHanziSimilar similar = createInstance(config.getSimilarClass(), IHanziSimilar.class);
            setSimilar(bs, dimension, similar);
        }
    }

    /**
     * 创建数据实例
     */
    @SuppressWarnings("rawtypes")
    private static IHanziData<?> createDataInstance(DataConfig config) {
        String dataClass = config.getDataClass();
        String dataPath = config.getDataPath();

        if (StringUtil.isBlank(dataClass)) {
            return null;
        }

        if (StringUtil.isNotBlank(dataPath)) {
            return createInstanceWithStringArg(dataClass, IHanziData.class, dataPath);
        } else {
            return createInstance(dataClass, IHanziData.class);
        }
    }

    /**
     * 通过反射创建实例（无参构造函数）
     */
    private static <T> T createInstance(String className, Class<T> expectedType) {
        try {
            Class<?> clazz = Class.forName(className);
            if (!expectedType.isAssignableFrom(clazz)) {
                throw new HanziSimilarException(className + " must implement " + expectedType.getName());
            }
            Constructor<?> constructor = clazz.getDeclaredConstructor();
            constructor.setAccessible(true);
            return expectedType.cast(constructor.newInstance());
        } catch (Exception e) {
            throw new HanziSimilarException("Failed to create instance of " + className, e);
        }
    }

    /**
     * 通过反射创建实例（带 String 参数的构造函数）
     */
    @SuppressWarnings("unchecked")
    private static <T> T createInstanceWithStringArg(String className, Class<T> expectedType, String arg) {
        try {
            Class<?> clazz = Class.forName(className);
            if (!expectedType.isAssignableFrom(clazz)) {
                throw new HanziSimilarException(className + " must implement " + expectedType.getName());
            }
            Constructor<?> constructor = clazz.getDeclaredConstructor(String.class);
            constructor.setAccessible(true);
            return (T) constructor.newInstance(arg);
        } catch (NoSuchMethodException e) {
            return createInstance(className, expectedType);
        } catch (Exception e) {
            throw new HanziSimilarException("Failed to create instance of " + className + " with arg: " + arg, e);
        }
    }

    /**
     * 设置维度权重
     */
    private static void setRate(HanziSimilarBs bs, String dimension, double rate) {
        switch (dimension) {
            case "bihuashu":
                bs.bihuashuRate(rate);
                break;
            case "jiegou":
                bs.jiegouRate(rate);
                break;
            case "bushou":
                bs.bushouRate(rate);
                break;
            case "sijiao":
                bs.sijiaoRate(rate);
                break;
            case "pinyin":
                bs.pinyinRate(rate);
                break;
            case "chaizi":
                bs.chaiziRate(rate);
                break;
            default:
                throw new HanziSimilarException("Unknown dimension: " + dimension);
        }
    }

    /**
     * 设置维度数据
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void setData(HanziSimilarBs bs, String dimension, IHanziData data) {
        switch (dimension) {
            case "bihuashu":
                bs.bihuashuData((IHanziData<Integer>) data);
                break;
            case "jiegou":
                bs.jiegouData((IHanziData<String>) data);
                break;
            case "bushou":
                bs.bushouData((IHanziData<String>) data);
                break;
            case "sijiao":
                bs.sijiaoData((IHanziData<String>) data);
                break;
            default:
                throw new HanziSimilarException("Unknown dimension for data: " + dimension);
        }
    }

    /**
     * 设置维度相似度算法
     */
    private static void setSimilar(HanziSimilarBs bs, String dimension, IHanziSimilar similar) {
        switch (dimension) {
            case "bihuashu":
                bs.bihuashuSimilar(similar);
                break;
            case "jiegou":
                bs.jiegouSimilar(similar);
                break;
            case "bushou":
                bs.bushouSimilar(similar);
                break;
            case "sijiao":
                bs.sijiaoSimilar(similar);
                break;
            case "pinyin":
                bs.pinyinSimilar(similar);
                break;
            case "chaizi":
                bs.chaiziSimilar(similar);
                break;
            default:
                throw new HanziSimilarException("Unknown dimension for similar: " + dimension);
        }
    }

    /**
     * 获取输入流
     */
    private static InputStream getInputStream(String path) throws IOException {
        if (path.startsWith("classpath:")) {
            String classpathPath = path.substring("classpath:".length());
            return Thread.currentThread().getContextClassLoader().getResourceAsStream(classpathPath);
        }

        File file = new File(path);
        if (file.exists() && file.isFile()) {
            return new FileInputStream(file);
        }

        InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(path);
        if (is != null) {
            return is;
        }

        if (path.startsWith("/")) {
            is = HanziSimilarConfigLoader.class.getResourceAsStream(path);
        }

        return is;
    }

}
