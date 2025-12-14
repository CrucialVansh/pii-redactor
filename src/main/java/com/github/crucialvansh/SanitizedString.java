package com.github.crucialvansh;
import java.util.regex.Matcher;


public class SanitizedString {
    private String leak;
    private PatternMatch pattern = new PatternMatch();
    private FullMask fullMask = new FullMask();


    public SanitizedString(String leak) {
        this.leak = leak;
    }

    public SanitizedString(String leak, PatternMatch pattern) {
        this.leak = leak;
        this.pattern = pattern;
    }

    public SanitizedString(String leak, FullMask fullMask) {
        this.leak = leak;
        this.fullMask = fullMask;
    }

    public SanitizedString(String leak, PatternMatch pattern, FullMask fullMask) {
        this.leak = leak;
        this.pattern = pattern;
        this.fullMask = fullMask;
    }

    public String sanitize() {
        return pattern.matcher(leak).replaceAll(fullMask.getMask());
    }
}
