package com.tufancoder.modernayok.model;

public class OnboardingModel {
    private final int image;
    private final String title;
    private final String description;

    public OnboardingModel(String title, String description, int image) {
        this.title = title;
        this.description = description;
        this.image = image;
    }

    public int getImage() {
        return image;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

}
