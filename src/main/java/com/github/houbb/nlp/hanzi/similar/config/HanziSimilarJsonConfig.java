package com.github.houbb.nlp.hanzi.similar.config;

import java.io.Serializable;

/**
 * HanziSimilar JSON 配置类
 *
 * @since 1.4.0
 */
public class HanziSimilarJsonConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 笔画数配置
     */
    private DimensionConfig bihuashu;

    /**
     * 结构配置
     */
    private DimensionConfig jiegou;

    /**
     * 部首配置
     */
    private DimensionConfig bushou;

    /**
     * 四角编码配置
     */
    private DimensionConfig sijiao;

    /**
     * 拼音配置
     */
    private SimilarConfig pinyin;

    /**
     * 拆字配置
     */
    private SimilarConfig chaizi;

    /**
     * 核心相似度算法配置
     */
    private SimilarConfig hanziSimilar;

    /**
     * 用户自定义数据配置
     */
    private DataConfig userDefineData;

    /**
     * 相似列表数据配置
     */
    private DataConfig hanziSimilarListData;

    public DimensionConfig getBihuashu() {
        return bihuashu;
    }

    public void setBihuashu(DimensionConfig bihuashu) {
        this.bihuashu = bihuashu;
    }

    public DimensionConfig getJiegou() {
        return jiegou;
    }

    public void setJiegou(DimensionConfig jiegou) {
        this.jiegou = jiegou;
    }

    public DimensionConfig getBushou() {
        return bushou;
    }

    public void setBushou(DimensionConfig bushou) {
        this.bushou = bushou;
    }

    public DimensionConfig getSijiao() {
        return sijiao;
    }

    public void setSijiao(DimensionConfig sijiao) {
        this.sijiao = sijiao;
    }

    public SimilarConfig getPinyin() {
        return pinyin;
    }

    public void setPinyin(SimilarConfig pinyin) {
        this.pinyin = pinyin;
    }

    public SimilarConfig getChaizi() {
        return chaizi;
    }

    public void setChaizi(SimilarConfig chaizi) {
        this.chaizi = chaizi;
    }

    public SimilarConfig getHanziSimilar() {
        return hanziSimilar;
    }

    public void setHanziSimilar(SimilarConfig hanziSimilar) {
        this.hanziSimilar = hanziSimilar;
    }

    public DataConfig getUserDefineData() {
        return userDefineData;
    }

    public void setUserDefineData(DataConfig userDefineData) {
        this.userDefineData = userDefineData;
    }

    public DataConfig getHanziSimilarListData() {
        return hanziSimilarListData;
    }

    public void setHanziSimilarListData(DataConfig hanziSimilarListData) {
        this.hanziSimilarListData = hanziSimilarListData;
    }

    @Override
    public String toString() {
        return "HanziSimilarJsonConfig{" +
                "bihuashu=" + bihuashu +
                ", jiegou=" + jiegou +
                ", bushou=" + bushou +
                ", sijiao=" + sijiao +
                ", pinyin=" + pinyin +
                ", chaizi=" + chaizi +
                ", hanziSimilar=" + hanziSimilar +
                ", userDefineData=" + userDefineData +
                ", hanziSimilarListData=" + hanziSimilarListData +
                '}';
    }

}
