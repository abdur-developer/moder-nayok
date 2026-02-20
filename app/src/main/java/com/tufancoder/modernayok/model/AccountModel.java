package com.tufancoder.modernayok.model;

import com.tufancoder.modernayok.others.MyMethod;

public class AccountModel {
    String id, name, username, email, district, country, time, profile_img;

    public AccountModel(String id, String name, String username, String email, String district, String country, String time, String profile_img) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.email = email;
        this.district = district;
        this.country = country;
        this.time = time;
        this.profile_img = profile_img;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return "@" + username;
    }

    public String getEmail() {
        return email;
    }


    public String getAddress() {
        return district + ", " + country;
    }

    public String getTime() {
        return time;
    }

    public String getProfile_img() {
        return MyMethod.ROOT_URL + profile_img;
    }
    public String getOld_img() {
        return profile_img;
    }

    public String getDistrict() {
        return district;
    }

    public String getCountry() {
        return country;
    }
}
