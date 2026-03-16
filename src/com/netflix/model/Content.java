package com.netflix.model;

public class Content {

    private String type;
    private String title;
    private double rating;

    public Content(String type, String title, double rating) {
        this.type = type;
        this.title = title;
        this.rating = rating;
    }

    public String getType() {
        return type;
    }

    public String getTitle() {
        return title;
    }

    public double getRating() {
        return rating;
    }

    public String toString() {
        return title + " (" + rating + ")";
    }
}