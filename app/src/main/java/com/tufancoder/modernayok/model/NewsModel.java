package com.tufancoder.modernayok.model;

public class NewsModel {
    private String title;
    private String description;
    private String pubDate;
    private String imageUrl;
    private String sourceId;
    private String sourceName;
    private String sourceUrl;
    private String sourceIcon;

    public NewsModel(String title, String description, String pubDate, String imageUrl, String sourceId, String sourceName, String sourceUrl, String sourceIcon) {
        this.title = title;
        this.description = description;
        this.pubDate = pubDate;
        this.imageUrl = imageUrl;
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.sourceUrl = sourceUrl;
        this.sourceIcon = sourceIcon;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getSourceId() {
        return sourceId;
    }

    public String getDescription() {
        return description;
    }

    public String getPubDate() {
        return pubDate;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public String getSourceName() {
        return sourceName;
    }

    public String getSourceUrl() {
        return sourceUrl;
    }

    public String getSourceIcon() {
        return sourceIcon;
    }
}

