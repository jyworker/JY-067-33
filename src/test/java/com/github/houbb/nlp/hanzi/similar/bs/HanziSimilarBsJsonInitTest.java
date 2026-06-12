package com.github.houbb.nlp.hanzi.similar.bs;

import org.junit.Test;

import java.util.List;

/**
 * JSON 配置初始化测试
 *
 * @since 1.4.0
 */
public class HanziSimilarBsJsonInitTest {

    @Test
    public void initFromJsonFullConfigTest() {
        double rate = HanziSimilarBs.newInstance()
                .initFromJson("classpath:hanzi-similar-config.json")
                .similar('末', '未');

        System.out.println("Full config similarity: " + rate);
        assert rate > 0 : "相似度应该大于0";
    }

    @Test
    public void initFromJsonSimpleConfigTest() {
        double rate = HanziSimilarBs.newInstance()
                .initFromJson("classpath:hanzi-similar-config-simple.json")
                .similar('末', '未');

        System.out.println("Simple config similarity: " + rate);
        assert rate > 0 : "相似度应该大于0";
    }

    @Test
    public void initFromJsonWithDefaultResourcesTest() {
        double rate = HanziSimilarBs.newInstance()
                .initFromJson("/hanzi-similar-config.json")
                .similar('末', '未');

        System.out.println("Default resource similarity: " + rate);
        assert rate > 0 : "相似度应该大于0";
    }

    @Test
    public void initFromJsonSimilarListTest() {
        List<String> similarList = HanziSimilarBs.newInstance()
                .initFromJson("classpath:hanzi-similar-config.json")
                .similarList('中', 10);

        System.out.println("Similar list for '中': " + similarList);
        assert similarList != null : "相似列表不应为null";
        assert similarList.size() <= 10 : "相似列表数量不应超过限制";
    }

    @Test
    public void mixedConfigTest() {
        double rate = HanziSimilarBs.newInstance()
                .initFromJson("classpath:hanzi-similar-config-simple.json")
                .bihuashuRate(3.0)
                .similar('末', '未');

        System.out.println("Mixed config similarity: " + rate);
        assert rate > 0 : "相似度应该大于0";
    }

}
