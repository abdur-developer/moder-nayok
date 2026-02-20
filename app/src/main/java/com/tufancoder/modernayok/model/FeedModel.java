package com.tufancoder.modernayok.model;

import com.tufancoder.modernayok.others.MyMethod;

import java.util.Objects;

public class FeedModel {
    private final String post_id, user_id, text, time, post_img, user_img, name, username;
    private String type;
    private int heard;


    public FeedModel(String post_id, String user_id, String text, String heard, String time, String post_img, String user_img, String name, String username, String type) {
        this.post_id = post_id;
        this.user_id = user_id;
        this.text = text;
        this.heard = Integer.parseInt(heard);
        this.time = time;
        this.post_img = post_img;
        this.user_img = user_img;
        this.name = name;
        this.username = username;
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setHeard(int heard) {
        this.heard = heard;
    }

    public String getPost_id() {
        return post_id;
    }

    public String getUser_id() {
        return user_id;
    }

    public String getText() {
        return text;
    }

    public String getHeardString() {
        return String.valueOf(heard);
    }

    public int getHeardInt() {
        return heard;
    }

    public String getTime() {
        return time;
    }

    public String getPost_img() {
        return getUrl(post_img);
    }

    private String getUrl(String url) {
        if (Objects.equals(type, "post")) return MyMethod.ROOT_URL + url;
        else return url;
    }

    public String getUser_img() {
        return getUrl(user_img);
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return "@" + username;
    }
}
