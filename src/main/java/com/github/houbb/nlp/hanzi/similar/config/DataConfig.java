package com.github.houbb.nlp.hanzi.similar.config;

import java.io.Serializable;

/**
 * 数据配置
 *
 * @since 1.4.0
 */
public class DataConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 数据文件路径
     */
    private String dataPath;

    /**
     * 数据实现类名
     */
    private String dataClass;

    public String getDataPath() {
        return dataPath;
    }

    public void setDataPath(String dataPath) {
        this.dataPath = dataPath;
    }

    public String getDataClass() {
        return dataClass;
    }

    public void setDataClass(String dataClass) {
        this.dataClass = dataClass;
    }

    @Override
    public String toString() {
        return "DataConfig{" +
                "dataPath='" + dataPath + '\'' +
                ", dataClass='" + dataClass + '\'' +
                '}';
    }

}
