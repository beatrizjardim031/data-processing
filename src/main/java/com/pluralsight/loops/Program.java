package com.pluralsight.loops;

import java.util.*;
import java.util.stream.Collectors;

public class Program {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        List<VideoGame> videoGames = new ArrayList<>();
        videoGames.add((new VideoGame("FIFA", "sports", 1.6)));
        videoGames.add((new VideoGame("The Last Of Us", "horror", 10.0)));
        videoGames.add((new VideoGame("Life Is Strange", "drama", 10.0)));
        videoGames.add((new VideoGame("Life Is Strange: Before The Storm", "drama", 10.0)));
        videoGames.add((new VideoGame("Undertale", "RPG", 10.0)));
        videoGames.add((new VideoGame("Deltarune", "RPG", 10.0)));
        videoGames.add((new VideoGame("Until Dawn", "horror", 9.8)));
        videoGames.add((new VideoGame("Stardew Valley", "RPG", 10.0)));

        System.out.print("What game do you want to play? ");
        String userChoice = input.nextLine();

        List<VideoGame> results = (getTitle(videoGames, userChoice));

        if (results.isEmpty()) {
            System.out.println("Sorry, I couldn't find what you are looking for...:(");
        } else {
            results.forEach(System.out::println);
        }

        System.out.println("The highest rate for a Video Game is: " + getHighestRating(videoGames));

        System.out.println("The games rated more than 8.0 are: ");
        getEightRate(videoGames);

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
}