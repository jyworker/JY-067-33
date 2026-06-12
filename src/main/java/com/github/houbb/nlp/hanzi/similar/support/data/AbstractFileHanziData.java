package com.github.houbb.nlp.hanzi.similar.support.data;

import com.github.houbb.heaven.util.io.StreamUtil;
import com.github.houbb.heaven.util.lang.StringUtil;
import com.github.houbb.nlp.hanzi.similar.api.IHanziData;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 抽象文件数据加载类，支持动态路径配置
 *
 * @param <T> 数据值类型
 * @since 1.4.0
 */
public abstract class AbstractFileHanziData<T> implements IHanziData<T> {

    /**
     * 数据文件路径
     */
    protected final String dataPath;

    /**
     * 数据映射
     */
    protected volatile Map<String, T> dataMap;

    /**
     * 构造函数
     *
     * @param dataPath 数据文件路径
     */
    public AbstractFileHanziData(String dataPath) {
        this.dataPath = dataPath;
    }

    @Override
    public Map<String, T> dataMap() {
        if (dataMap == null) {
            synchronized (this) {
                if (dataMap == null) {
                    dataMap = loadData();
                }
            }
        }
        return dataMap;
    }

    /**
     * 加载数据
     *
     * @return 数据映射
     */
    protected Map<String, T> loadData() {
        List<String> lines = StreamUtil.readAllLines(dataPath);
        Map<String, T> map = new HashMap<>(lines.size());

        for (String line : lines) {
            if (StringUtil.isBlank(line)) {
                continue;
            }
            String[] strings = line.split(StringUtil.BLANK);
            if (strings.length >= 2) {
                String key = strings[0];
                T value = parseValue(strings[1]);
                map.put(key, value);
            }
        }

        return map;
    }

    /**
     * 解析值
     *
     * @param valueStr 值字符串
     * @return 解析后的值
     */
    protected abstract T parseValue(String valueStr);

    /**
     * 获取数据路径
     *
     * @return 数据路径
     */
    public String getDataPath() {
        return dataPath;
    }

}
