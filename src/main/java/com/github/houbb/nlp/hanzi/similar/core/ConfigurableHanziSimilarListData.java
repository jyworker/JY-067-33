package com.github.houbb.nlp.hanzi.similar.core;

import com.github.houbb.heaven.util.guava.Guavas;
import com.github.houbb.heaven.util.io.StreamUtil;
import com.github.houbb.heaven.util.lang.StringUtil;
import com.github.houbb.heaven.util.util.MapUtil;
import com.github.houbb.nlp.hanzi.similar.api.IHanziSimilarListData;

import java.util.List;
import java.util.Map;

/**
 * 可配置的相似列表数据，支持动态路径
 *
 * @since 1.4.0
 */
public class ConfigurableHanziSimilarListData implements IHanziSimilarListData {

    private final String dataPath;

    private volatile Map<String, List<String>> map;

    public ConfigurableHanziSimilarListData(String dataPath) {
        this.dataPath = dataPath;
        this.map = Guavas.newHashMap();
    }

    @Override
    public List<String> similarList(String word) {
        if (MapUtil.isEmpty(map)) {
            initDataMap();
        }
        return map.get(word);
    }

    private void initDataMap() {
        if (MapUtil.isNotEmpty(map)) {
            return;
        }

        synchronized (map) {
            if (MapUtil.isEmpty(map)) {
                List<String> lines = StreamUtil.readAllLines(dataPath);

                for (String line : lines) {
                    if (StringUtil.isBlank(line)) {
                        continue;
                    }
                    String[] words = line.split(" ");
                    if (words.length >= 2) {
                        List<String> list = StringUtil.toCharStringList(words[1]);
                        map.put(words[0], list);
                    }
                }
            }
        }
    }

    public String getDataPath() {
        return dataPath;
    }

}
