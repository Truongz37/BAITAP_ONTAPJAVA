package com.example.bt_recyclerview;

public class HealthItem {
    private String title;
    private String summary;
    private int imageRes;

    public HealthItem(String title, String summary, int imageRes) {
        this.title = title;
        this.summary = summary;
        this.imageRes = imageRes;
    }

    public String getTitle() { return title; }
    public String getSummary() { return summary; }
    public int getImageRes() { return imageRes; }
}
