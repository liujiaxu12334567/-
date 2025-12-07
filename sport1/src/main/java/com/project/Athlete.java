package com.project;

import java.util.Random;

public class Athlete {
    private int athleteId; // 主关键字
    private String name;
    private String sport;
    private String country;
    private int medals;
    private int birthYear;

    public Athlete(int athleteId, String name, String sport, String country, int medals, int birthYear) {
        this.athleteId = athleteId;
        this.name = name;
        this.sport = sport;
        this.country = country;
        this.medals = medals;
        this.birthYear = birthYear;
    }

    public int getAthleteId() { return athleteId; }
    public String getName() { return name; }
    public String getSport() { return sport; }
    public String getCountry() { return country; }
    public int getMedals() { return medals; }
    public int getBirthYear() { return birthYear; }

    public static Athlete random(Random rnd) {
        int id = rnd.nextInt(90000) + 10000;
        String[] surnames = {"张", "李", "王", "刘", "陈", "杨", "赵", "黄"};
        String[] firstNames = {"伟", "芳", "娜", "强", "磊", "军", "敏", "静"};
        String name = surnames[rnd.nextInt(surnames.length)] + firstNames[rnd.nextInt(firstNames.length)];
        String[] sports = {"游泳", "田径", "羽毛球", "乒乓球", "跳水", "举重", "体操", "射击"};
        String sport = sports[rnd.nextInt(sports.length)];
        String[] countries = {"中国", "美国", "日本", "英国", "德国", "法国", "俄罗斯", "澳大利亚"};
        String country = countries[rnd.nextInt(countries.length)];
        int medals = rnd.nextInt(31);
        int birthYear = 1980 + rnd.nextInt(26);
        return new Athlete(id, name, sport, country, medals, birthYear);
    }

    @Override
    public String toString() {
        return String.format("Athlete{id=%d, name='%s', sport='%s', country='%s', medals=%d, born=%d}",
                athleteId, name, sport, country, medals, birthYear);
    }
}
