package com.pluralsight.loops;

import java.util.*;
import java.util.stream.Collectors;

public class Program {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        List<VideoGame> videoGames = new ArrayList<>();

        videoGames.add((new VideoGame("FIFA", "sports", 1993, 1.6)));
        videoGames.add((new VideoGame("The Last Of Us", "horror", 2013, 10.0)));
        videoGames.add((new VideoGame("Life Is Strange", "drama", 2015,10.0)));
        videoGames.add((new VideoGame("Life Is Strange: Before The Storm", "drama", 2017, 10.0)));
        videoGames.add((new VideoGame("Undertale", "RPG", 2015, 10.0)));
        videoGames.add((new VideoGame("Deltarune", "RPG", 2018, 10.0)));
        videoGames.add((new VideoGame("Until Dawn", "horror", 2015, 9.8)));
        videoGames.add((new VideoGame("Stardew Valley", "RPG", 2016, 10.0)));

        System.out.print("What game do you want to play? ");
        String userChoice = input.nextLine();

        List<VideoGame> results = (getTitle(videoGames, userChoice));

        if (results.isEmpty()) {
            System.out.println("Sorry, I couldn't find what you are looking for...:(");
        } else {
            results.forEach(System.out::println);
        }

        System.out.println("\nThe highest rate for a Video Game is: " + getHighestRating(videoGames) + "\n");

        System.out.println("The games rated more than 8.0 are: ");
        getEightRate(videoGames);

        System.out.println("\nThis is the oldest game release date from the list: " + getSmallestYear(videoGames));

        System.out.println("\nThis is the newest game release date from the list: " + getLargestYear(videoGames)+ "\n");

    }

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
                .filter(videoGame -> videoGame.getTitle().equalsIgnoreCase(userChoice))
                .collect(Collectors.toList());
    }

    public static int getSmallestYear(List<VideoGame> videoGames) {
        return videoGames.stream().mapToInt(VideoGame :: getReleaseYear).min().orElse(0);
    }

    public static int getLargestYear(List<VideoGame> videoGames) {
        return videoGames.stream().mapToInt(VideoGame :: getReleaseYear).max().orElse(0);
    }
}