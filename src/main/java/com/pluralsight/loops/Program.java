package com.pluralsight.loops;

import java.util.*;
import java.util.stream.Collectors;

public class Program {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        List<VideoGame> videoGames = getGames();

        System.out.print("What game do you want to play? ");
        String userChoice = input.nextLine();

        List<VideoGame> results = (getTitle(videoGames, userChoice));

        checkIfEmpty(results);
        System.out.print("\nWhat genre do you want to play? ");
        userChoice = input.nextLine();

        results = (getGenre(videoGames, userChoice));

        checkIfEmpty(results);

        System.out.println("\nThe highest rate for a Video Game is: " + getHighestRating(videoGames) + "\n");

        System.out.println("The games rated more than 8.0 are: ");
        getEightRate(videoGames);

        System.out.println("\nThis is the oldest game release date from the list: " + getSmallestYear(videoGames));

        System.out.println("\nThis is the newest game release date from the list: " + getLargestYear(videoGames)+ "\n");

        System.out.printf("The average rate for our Video Games is: %.2f%n", getAverageRating(videoGames));

        System.out.println("\nHere is the Game list in alphabetical order: ");
        getSortedByTitle(videoGames);
    }
//  methods

    public static double getHighestRating(List<VideoGame> videoGames) {
        return videoGames.stream().mapToDouble(VideoGame :: getRating).max().orElse(0.0);
    }

    public static void getEightRate(List<VideoGame> videoGames) {
        videoGames.stream()
                .filter(videoGame -> videoGame.getRating() > 8)
                .forEach(System.out::println);
    }

    public static List<VideoGame> getTitle(List<VideoGame> videoGames, String userChoice) {
        return videoGames.stream()
                .filter(videoGame -> videoGame.getTitle().toLowerCase().contains(userChoice))
                .collect(Collectors.toList());
    }

    public static int getSmallestYear(List<VideoGame> videoGames) {
        return videoGames.stream().mapToInt(VideoGame :: getReleaseYear).min().orElse(0);
    }

    public static int getLargestYear(List<VideoGame> videoGames) {
        return videoGames.stream().mapToInt(VideoGame :: getReleaseYear).max().orElse(0);
    }

    public static List<VideoGame> getGames() {
        List<VideoGame> videoGames = new ArrayList<>();

        videoGames.add((new VideoGame("FIFA", "sports", 1993, 1.6)));
        videoGames.add((new VideoGame("The Last Of Us", "horror", 2013, 10.0)));
        videoGames.add((new VideoGame("Life Is Strange", "drama", 2015,10.0)));
        videoGames.add((new VideoGame("Life Is Strange: Before The Storm", "drama", 2017, 10.0)));
        videoGames.add((new VideoGame("Undertale", "RPG", 2015, 10.0)));
        videoGames.add((new VideoGame("Deltarune", "RPG", 2018, 10.0)));
        videoGames.add((new VideoGame("Until Dawn", "horror", 2015, 9.8)));
        videoGames.add((new VideoGame("Stardew Valley", "RPG", 2016, 10.0)));

        return videoGames;
    }

    public static double getAverageRating (List<VideoGame> videoGames) {
        return videoGames.stream().mapToDouble(VideoGame :: getRating).average().orElse(0.0);
    }

    public static List<VideoGame> getGenre(List<VideoGame> videoGames, String userChoice) {
        return videoGames.stream()
                .filter(videoGame -> videoGame.getGenre().toLowerCase().contains(userChoice))
                .collect(Collectors.toList());
    }

    public static void checkIfEmpty(List<VideoGame> results) {
        if (results.isEmpty()) {
            System.out.println("Sorry, I couldn't find what you are looking for...:(");
        } else {
            results.forEach(System.out::println);
        }
    }

    public static void getSortedByTitle(List<VideoGame> videoGames) {
        videoGames.stream()
                .sorted(Comparator.comparing(VideoGame :: getTitle))
                .forEach(System.out::println);
    }





}