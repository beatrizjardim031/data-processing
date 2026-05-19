package com.pluralsight.loops;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class VideoGameTest {

    @Test
    public void this_method_should_get_title() {
        VideoGame videoGame = new VideoGame("The walking dead", "horror", 8.7);

        String expected = "The walking dead";

        assertEquals(expected, videoGame.getTitle());
    }

    @Test
    public void this_method_should_get_genre() {
        VideoGame videoGame = new VideoGame("The walking dead", "horror", 8.7);

        String expected = "horror";

        assertEquals(expected, videoGame.getGenre());
    }

    @Test
    public void this_method_should_get_rating() {
        VideoGame videoGame = new VideoGame("The walking dead", "horror", 8.7);

        double expected = 8.7;

        assertEquals(expected, videoGame.getRating());
    }
}