package com.github.crucialvansh;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class PatternMatch {
    private final Pattern pattern;

    public PatternMatch(String pattern) {
        this.pattern = Pattern.compile(pattern);
    }

    public PatternMatch() {
        this.pattern = Pattern.compile("");
    }

    public Pattern getPattern() {
        return pattern;
    }

    public Matcher matcher(String text) {
        return this.pattern.matcher(text);
    }

}
