package com.github.crucialvansh;

public class FullMask {
    private String mask;
    public FullMask(String mask) {
        this.mask = mask;
    }
    public FullMask() {
        this.mask = "*******";
    }

    public String getMask() {
        return mask;
    }
}
