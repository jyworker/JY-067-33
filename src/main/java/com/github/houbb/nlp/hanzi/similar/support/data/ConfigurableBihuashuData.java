package com.github.houbb.nlp.hanzi.similar.support.data;

/**
 * 可配置笔画数数据，支持动态路径
 *
 * @since 1.4.0
 */
public class ConfigurableBihuashuData extends AbstractFileHanziData<Integer> {

    public ConfigurableBihuashuData(String dataPath) {
        super(dataPath);
    }

    @Override
    protected Integer parseValue(String valueStr) {
        return Integer.valueOf(valueStr);
    }

}
