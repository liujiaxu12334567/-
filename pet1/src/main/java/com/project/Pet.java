package com.project;

import java.util.Random;

public class Pet {
    private int petId; // 主关键字
    private String name;
    private String species; // 物种
    private String breed; // 品种
    private int age;
    private double weight; // kg

    public Pet(int petId, String name, String species, String breed, int age, double weight) {
        this.petId = petId;
        this.name = name;
        this.species = species;
        this.breed = breed;
        this.age = age;
        this.weight = weight;
    }

    public int getPetId() { return petId; }
    public String getName() { return name; }
    public String getSpecies() { return species; }
    public String getBreed() { return breed; }
    public int getAge() { return age; }
    public double getWeight() { return weight; }

    public static Pet random(Random rnd) {
        int id = rnd.nextInt(9000) + 1000;
        String[] names = {"小白", "旺财", "咪咪", "豆豆", "毛毛", "乐乐", "妞妞", "球球"};
        String name = names[rnd.nextInt(names.length)];
        String[] species = {"狗", "猫", "兔子", "仓鼠", "鹦鹉", "乌龟", "金鱼", "龙猫"};
        String specie = species[rnd.nextInt(species.length)];
        String[] dogBreeds = {"金毛", "哈士奇", "泰迪", "柯基", "萨摩耶", "拉布拉多", "博美", "吉娃娃"};
        String[] catBreeds = {"英短", "美短", "波斯猫", "暹罗猫", "布偶猫", "加菲猫", "缅因猫", "折耳猫"};
        String breed;
        if (specie.equals("狗")) {
            breed = dogBreeds[rnd.nextInt(dogBreeds.length)];
        } else if (specie.equals("猫")) {
            breed = catBreeds[rnd.nextInt(catBreeds.length)];
        } else {
            breed = "普通" + specie;
        }
        int age = 1 + rnd.nextInt(15);
        double weight = 1.0 + rnd.nextDouble() * 49.0;
        return new Pet(id, name, specie, breed, age, Math.round(weight * 10.0) / 10.0);
    }

    @Override
    public String toString() {
        return String.format("Pet{id=%d, name='%s', species='%s', breed='%s', age=%d, weight=%.1fkg}",
                petId, name, species, breed, age, weight);
    }
}
