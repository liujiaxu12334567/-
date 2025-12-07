package com.project;

import java.util.Random;

public class Movie {
    private int movieId; // 主关键字 (电影ID)
    private String title;
    private String director;
    private String genre;
    private double rating; // 评分 (0.0-10.0)
    private int duration; // 时长(分钟)

    public Movie(int movieId, String title, String director, String genre, double rating, int duration) {
        this.movieId = movieId;
        this.title = title;
        this.director = director;
        this.genre = genre;
        this.rating = rating;
        this.duration = duration;
    }

    public int getMovieId() { return movieId; }
    public String getTitle() { return title; }
    public String getDirector() { return director; }
    public String getGenre() { return genre; }
    public double getRating() { return rating; }
    public int getDuration() { return duration; }

    public void setMovieId(int movieId) { this.movieId = movieId; }
    public void setTitle(String title) { this.title = title; }
    public void setDirector(String director) { this.director = director; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setRating(double rating) { this.rating = rating; }
    public void setDuration(int duration) { this.duration = duration; }

    public static Movie random(Random rnd) {
        int id = rnd.nextInt(900000) + 100000; // 100000-999999
        String[] directors = {"张艺谋", "陈凯歌", "冯小刚", "徐克", "姜文", "贾樟柯", "李安"};
        String[] adjectives = {"无名", "英雄", "传奇", "迷失", "寻找", "追忆", "最后的", "第一次"};
        String[] nouns = {"时光", "记忆", "青春", "梦想", "旅程", "战争", "爱情", "童年"};
        String director = directors[rnd.nextInt(directors.length)];
        String title = adjectives[rnd.nextInt(adjectives.length)] + nouns[rnd.nextInt(nouns.length)];
        String[] genres = {"动作", "喜剧", "剧情", "科幻", "爱情", "悬疑", "战争", "纪录片"};
        String genre = genres[rnd.nextInt(genres.length)];
        double rating = 5.0 + rnd.nextDouble() * 5.0; // 5.0-10.0
        int duration = 80 + rnd.nextInt(100); // 80-179分钟
        return new Movie(id, title, director, genre, Math.round(rating * 10.0) / 10.0, duration);
    }

    @Override
    public String toString() {
        return String.format("Movie{id=%d, title='%s', director='%s', genre='%s', rating=%.1f, duration=%dmin}",
                movieId, title, director, genre, rating, duration);
    }
}
