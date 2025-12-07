package com.project;

import java.util.Random;

public class Game {
    private int gameId; // 主关键字
    private String title;
    private String genre;
    private String developer;
    private double rating; // 评分 (6.0-10.0)
    private int releaseYear;

    public Game(int gameId, String title, String genre, String developer, double rating, int releaseYear) {
        this.gameId = gameId;
        this.title = title;
        this.genre = genre;
        this.developer = developer;
        this.rating = rating;
        this.releaseYear = releaseYear;
    }

    public int getGameId() { return gameId; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public String getDeveloper() { return developer; }
    public double getRating() { return rating; }
    public int getReleaseYear() { return releaseYear; }

    public static Game random(Random rnd) {
        int id = rnd.nextInt(90000) + 10000;
        String[] prefixes = {"超级", "最终", "传奇", "永恒", "魔幻", "未来", "极限", "无限"};
        String[] themes = {"战士", "冒险", "世界", "传说", "幻想", "竞技", "英雄", "帝国"};
        String title = prefixes[rnd.nextInt(prefixes.length)] + themes[rnd.nextInt(themes.length)];
        String[] genres = {"动作", "冒险", "角色扮演", "射击", "策略", "模拟", "竞速", "体育"};
        String genre = genres[rnd.nextInt(genres.length)];
        String[] developers = {"暴雪", "任天堂", "EA", "育碧", "卡普空", "史克威尔", "索尼", "微软"};
        String developer = developers[rnd.nextInt(developers.length)];
        double rating = 6.0 + rnd.nextDouble() * 4.0;
        int releaseYear = 2010 + rnd.nextInt(14);
        return new Game(id, title, genre, developer, Math.round(rating * 10.0) / 10.0, releaseYear);
    }

    @Override
    public String toString() {
        return String.format("Game{id=%d, title='%s', genre='%s', developer='%s', rating=%.1f, year=%d}",
                gameId, title, genre, developer, rating, releaseYear);
    }
}
