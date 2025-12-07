package com.project;

import java.util.Random;

public class Song {
    private int id; // 主关键字
    private String title;
    private String artist;
    private String album;
    private int durationSeconds; // 时长(秒)
    private int popularity; // 热度(0-100)

    public Song(int id, String title, String artist, String album, int durationSeconds, int popularity) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.durationSeconds = durationSeconds;
        this.popularity = popularity;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public String getAlbum() { return album; }
    public int getDurationSeconds() { return durationSeconds; }
    public int getPopularity() { return popularity; }

    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setArtist(String artist) { this.artist = artist; }
    public void setAlbum(String album) { this.album = album; }
    public void setDurationSeconds(int durationSeconds) { this.durationSeconds = durationSeconds; }
    public void setPopularity(int popularity) { this.popularity = popularity; }

    public static Song random(Random rnd) {
        int id = rnd.nextInt(90000) + 10000; // 10000-99999
        String[] artists = {"周杰伦","林俊杰","陈奕迅","邓紫棋","朴树","毛不易"};
        String[] words = {"星","梦","夜","风","雨","海","花","心","光","影"};
        String artist = artists[rnd.nextInt(artists.length)];
        String title = words[rnd.nextInt(words.length)] + words[rnd.nextInt(words.length)] + "之" + words[rnd.nextInt(words.length)];
        String album = artist + "精选" + (rnd.nextInt(9) + 1);
        int duration = 120 + rnd.nextInt(240); // 2-6 分钟
        int popularity = rnd.nextInt(101);
        return new Song(id, title, artist, album, duration, popularity);
    }

    @Override
    public String toString() {
        return String.format("Song{id=%d, title='%s', artist='%s', album='%s', duration=%ds, popularity=%d}",
                id, title, artist, album, durationSeconds, popularity);
    }
}
