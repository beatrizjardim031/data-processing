package com.pluralsight.loops;

public class VideoGame {
    private String title;
    private String genre;
    private double rating;
    private int releaseYear;

    public VideoGame(String title, String genre, int releaseYear, double rating) {
        this.title = title;
        this.genre = genre;
        this.releaseYear = releaseYear;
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

    public int getReleaseYear() {
        return releaseYear;
    }

    @Override
    public String toString() {
        return String.format("Title: %s | genre: %s | release year: %d | Rating: %.2f", title, genre, releaseYear, rating);
    }
}
