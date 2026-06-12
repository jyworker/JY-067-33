package com.github.houbb.nlp.hanzi.similar.config;

import java.io.Serializable;

/**
 * 维度配置，包含数据和相似度算法
 *
 * @since 1.4.0
 */
public class DimensionConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 权重占比
     */
    private Double rate;

    /**
     * 数据配置
     */
    private DataConfig data;

    /**
     * 相似度算法配置
     */
    private SimilarConfig similar;

    public Double getRate() {
        return rate;
    }

    public void setRate(Double rate) {
        this.rate = rate;
    }

    public DataConfig getData() {
        return data;
    }

    public void setData(DataConfig data) {
        this.data = data;
    }

    public SimilarConfig getSimilar() {
        return similar;
    }

    public void setSimilar(SimilarConfig similar) {
        this.similar = similar;
    }

    @Override
    public String toString() {
        return "DimensionConfig{" +
                "rate=" + rate +
                ", data=" + data +
                ", similar=" + similar +
                '}';
    }

}
