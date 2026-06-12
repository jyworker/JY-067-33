package com.github.houbb.nlp.hanzi.similar.support.data;

/**
 * 可配置字符串类型数据，支持动态路径
 * 适用于结构、部首、四角编码等
 *
 * @since 1.4.0
 */
public class ConfigurableStringData extends AbstractFileHanziData<String> {

    public ConfigurableStringData(String dataPath) {
        super(dataPath);
    }

    @Override
    protected String parseValue(String valueStr) {
        return valueStr;
    }

}
