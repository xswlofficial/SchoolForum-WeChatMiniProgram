package com.xcx.common.filter;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class SensitiveWordInit {

    private static final Logger logger = LoggerFactory.getLogger(SensitiveWordInit.class);

    private static final String DEFAULT_SENSITIVE_WORD_FILE = "sensitive-words.txt";

    @Autowired
    private SensitiveWordFilter sensitiveWordFilter;

    @PostConstruct
    public void init() {
        try {
            List<String> words = loadSensitiveWords();
            if (words.isEmpty()) {
                logger.warn("敏感词库为空，请检查 {} 文件是否存在", DEFAULT_SENSITIVE_WORD_FILE);
                return;
            }
            sensitiveWordFilter.loadWords(words);
            logger.info("敏感词库加载成功，共加载 {} 个敏感词", sensitiveWordFilter.getWordCount());
        } catch (Exception e) {
            logger.error("敏感词库加载失败: {}", e.getMessage(), e);
        }
    }

    private List<String> loadSensitiveWords() throws Exception {
        List<String> words = new ArrayList<>();

        ClassPathResource resource = new ClassPathResource(DEFAULT_SENSITIVE_WORD_FILE);
        if (!resource.exists()) {
            logger.warn("敏感词文件不存在: {}，使用默认词库", DEFAULT_SENSITIVE_WORD_FILE);
            return getDefaultSensitiveWords();
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String trimmed = line.trim();
                if (!trimmed.isEmpty() && !trimmed.startsWith("#")) {
                    words.add(trimmed);
                }
            }
        }

        return words;
    }

    private List<String> getDefaultSensitiveWords() {
        List<String> defaultWords = new ArrayList<>();
        defaultWords.add("fuck");
        defaultWords.add("shit");
        defaultWords.add("bitch");
        defaultWords.add("damn");
        defaultWords.add("hell");
        defaultWords.add("王八");
        defaultWords.add("狗日的");
        defaultWords.add("他妈的");
        defaultWords.add("傻逼");
        defaultWords.add("傻B");
        defaultWords.add("智障");
        defaultWords.add("废物");
        defaultWords.add("垃圾");
        return defaultWords;
    }
}
