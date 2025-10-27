package com.example.flowerstore;

public enum Color {
    RED("B82000"),
    BLUE("007EB8"),
    PINK("B8007E");

    private String hexCode;
    private Color(String hexCode) {
        this.hexCode = hexCode;
    }

    public String getHexCode() {
        return this.hexCode;
    }
}
