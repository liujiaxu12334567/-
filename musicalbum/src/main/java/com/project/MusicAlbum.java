package com.project;

import java.util.Random;

public class MusicAlbum {
    private int albumId; // 主关键字
    private String albumName;
    private String artist;
    private String genre;
    private int releaseYear;
    private double price;

    public MusicAlbum() {}

    public MusicAlbum(int albumId, String albumName, String artist, String genre, int releaseYear, double price) {
        this.albumId = albumId;
        this.albumName = albumName;
        this.artist = artist;
        this.genre = genre;
        this.releaseYear = releaseYear;
        this.price = price;
    }

    // 随机生成音乐专辑数据
    public static MusicAlbum random(Random rnd) {
        String[] albumNames = {"月光奏鸣曲", "蓝色多瑙河", "命运交响曲", "四季", "天鹅湖", 
                              "卡农", "小夜曲", "幻想即兴曲", "悲怆奏鸣曲", "春之声"};
        String[] artists = {"贝多芬", "莫扎特", "巴赫", "肖邦", "柴可夫斯基", 
                           "舒伯特", "德彪西", "李斯特", "门德尔松", "拉赫玛尼诺夫"};
        String[] genres = {"古典", "爵士", "摇滚", "流行", "民谣", "电子", "嘻哈", "乡村"};

        return new MusicAlbum(
            rnd.nextInt(90000) + 10000, // 10000-99999
            albumNames[rnd.nextInt(albumNames.length)],
            artists[rnd.nextInt(artists.length)],
            genres[rnd.nextInt(genres.length)],
            rnd.nextInt(25) + 2000, // 2000-2024
            50 + rnd.nextDouble() * 450 // 50-500
        );
    }

    // Getter和Setter方法
    public int getAlbumId() { return albumId; }
    public void setAlbumId(int albumId) { this.albumId = albumId; }

    public String getAlbumName() { return albumName; }
    public void setAlbumName(String albumName) { this.albumName = albumName; }

    public String getArtist() { return artist; }
    public void setArtist(String artist) { this.artist = artist; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public int getReleaseYear() { return releaseYear; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return String.format("专辑ID:%-6d 名称:%-10s 艺术家:%-8s 类型:%-4s 年份:%d 价格:%.1f元", 
                           albumId, albumName, artist, genre, releaseYear, price);
    }
}