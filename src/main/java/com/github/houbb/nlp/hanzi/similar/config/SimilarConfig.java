package com.github.houbb.nlp.hanzi.similar.config;

import java.io.Serializable;

/**
 * 相似度算法配置
 *
 * @since 1.4.0
 */
public class SimilarConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 权重占比
     */
    private Double rate;

    /**
     * 相似度实现类名
     */
    private String similarClass;

    public Double getRate() {
        return rate;
    }

    public void setRate(Double rate) {
        this.rate = rate;
    }

    public String getSimilarClass() {
        return similarClass;
    }

    public void setSimilarClass(String similarClass) {
        this.similarClass = similarClass;
    }

    @Override
    public String toString() {
        return "SimilarConfig{" +
                "rate=" + rate +
                ", similarClass='" + similarClass + '\'' +
                '}';
    }

}
