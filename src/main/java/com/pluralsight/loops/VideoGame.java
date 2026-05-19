package com.pluralsight.loops;

public class VideoGame {
    private String title;
    private String genre;
    private double rating;

    public VideoGame(String title, String genre, double rating) {
        this.title = title;
        this.genre = genre;
        this.rating = rating;
    }

    public String getTitle() {
        return title;
    }


    public String getGenre() {
        return genre;
    }


    public double getRating() {
        return rating;
    }

    @Override
    public String toString() {
        return String.format("Title: %s | genre: %s | Rating: %.2f", title, genre, rating);
    }
}
