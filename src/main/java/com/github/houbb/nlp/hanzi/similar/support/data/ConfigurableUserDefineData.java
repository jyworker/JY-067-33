package com.github.houbb.nlp.hanzi.similar.support.data;

/**
 * 可配置用户自定义数据，支持动态路径
 *
 * @since 1.4.0
 */
public class ConfigurableUserDefineData extends AbstractFileHanziData<Double> {

    public ConfigurableUserDefineData(String dataPath) {
        super(dataPath);
    }

    @Override
    protected Double parseValue(String valueStr) {
        return Double.valueOf(valueStr);
    }

}
