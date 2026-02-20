package com.tufancoder.modernayok.model;

public class ShaheedModel {
    int id;
    String name, occupation, institution, date, image_url;

    public ShaheedModel(int id, String name, String occupation, String institution, String date, String image_url) {
        this.id = id;
        this.name = name;
        this.occupation = occupation;
        this.institution = institution;
        this.date = date;
        this.image_url = image_url;
    }

    public String getId() {
        return String.valueOf(id);
    }

    public String getName() {
        return name;
    }

    public String getOccupation() {
        return occupation;
    }

    public String getInstitution() {
        return institution;
    }

    public String getDate() {
        return date;
    }

    public String getImage_url() {
        return image_url;
    }
}
