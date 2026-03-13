package com.xcx.common.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class SensitiveWordFilter {

    private static final Logger logger = LoggerFactory.getLogger(SensitiveWordFilter.class);

    private static final Pattern HTML_TAG_PATTERN = Pattern.compile("<[^>]+>");

    private final Set<String> sensitiveWords = new HashSet<>();
    private volatile boolean initialized = false;

    public void loadWords(Collection<String> words) {
        synchronized (this) {
            sensitiveWords.clear();
            for (String word : words) {
                if (word != null && !word.trim().isEmpty()) {
                    sensitiveWords.add(word.trim().toLowerCase());
                }
            }
            initialized = true;
            logger.info("敏感词库加载完成，共 {} 个敏感词", sensitiveWords.size());
        }
    }

    public void addWord(String word) {
        if (word != null && !word.trim().isEmpty()) {
            sensitiveWords.add(word.trim().toLowerCase());
        }
    }

    public void removeWord(String word) {
        if (word != null && !word.trim().isEmpty()) {
            sensitiveWords.remove(word.trim().toLowerCase());
        }
    }

    public String filter(String text) {
        return filter(text, '*');
    }

    public String filter(String text, char replaceChar) {
        if (text == null || text.isEmpty() || !initialized || sensitiveWords.isEmpty()) {
            return text;
        }

        if (containsHtmlTags(text)) {
            return filterHtmlText(text, replaceChar);
        }

        return filterPlainText(text, replaceChar);
    }

    private boolean containsHtmlTags(String text) {
        return HTML_TAG_PATTERN.matcher(text).find();
    }

    private String filterHtmlText(String text, char replaceChar) {
        List<String> tags = new ArrayList<>();
        Matcher matcher = HTML_TAG_PATTERN.matcher(text);

        StringBuffer sb = new StringBuffer();
        int index = 0;
        while (matcher.find()) {
            tags.add(matcher.group());
            matcher.appendReplacement(sb, "___TAG_" + index + "___");
            index++;
        }
        matcher.appendTail(sb);

        String textWithoutTags = sb.toString();
        String filteredText = filterPlainText(textWithoutTags, replaceChar);

        StringBuffer result = new StringBuffer();
        Matcher tagMatcher = Pattern.compile("___TAG_(\\d+)___").matcher(filteredText);
        int tagIndex = 0;
        while (tagMatcher.find()) {
            tagMatcher.appendReplacement(result, Matcher.quoteReplacement(tags.get(tagIndex)));
            tagIndex++;
        }
        tagMatcher.appendTail(result);

        return result.toString();
    }

    private String filterPlainText(String text, char replaceChar) {
        String result = text;
        Set<String> foundWords = findAllSensitiveWords(text);

        List<String> sortedWords = new ArrayList<>(foundWords);
        sortedWords.sort((a, b) -> b.length() - a.length());

        for (String word : sortedWords) {
            String replacement = repeatChar(replaceChar, word.length());
            result = result.replaceAll("(?i)" + escapeRegex(word), Matcher.quoteReplacement(replacement));
        }

        return result;
    }

    private String repeatChar(char c, int count) {
        char[] chars = new char[count];
        Arrays.fill(chars, c);
        return new String(chars);
    }

    private String escapeRegex(String str) {
        return str.replaceAll("[\\\\^$.|?*+()\\[\\]{}]", "\\\\$0");
    }

    public boolean containsSensitiveWord(String text) {
        if (text == null || text.isEmpty() || !initialized) {
            return false;
        }

        String textOnly = extractTextOnly(text);
        String lowerText = textOnly.toLowerCase();

        for (String word : sensitiveWords) {
            if (lowerText.contains(word)) {
                return true;
            }
        }
        return false;
    }

    private String extractTextOnly(String text) {
        if (!containsHtmlTags(text)) {
            return text;
        }
        return HTML_TAG_PATTERN.matcher(text).replaceAll(" ");
    }

    public Set<String> findAllSensitiveWords(String text) {
        Set<String> result = new HashSet<>();
        if (text == null || text.isEmpty() || !initialized) {
            return result;
        }

        String textOnly = extractTextOnly(text);
        String lowerText = textOnly.toLowerCase();

        for (String word : sensitiveWords) {
            if (lowerText.contains(word)) {
                result.add(word);
            }
        }
        return result;
    }

    public boolean isInitialized() {
        return initialized;
    }

    public int getWordCount() {
        return sensitiveWords.size();
    }
}
