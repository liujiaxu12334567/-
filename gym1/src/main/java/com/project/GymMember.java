package com.project;

import java.util.Random;

/**
 * 健身房会员实体类
 * 包含6个属性：会员ID、姓名、会员类型、年龄、体重、加入年份
 */
public class GymMember {
    private int memberId;           // 主关键字：会员ID
    private String name;            // 姓名
    private String membershipType;  // 会员类型
    private int age;                // 年龄
    private double weight;          // 体重(kg)
    private int joinYear;           // 加入年份

    public GymMember(int memberId, String name, String membershipType, int age, double weight, int joinYear) {
        this.memberId = memberId;
        this.name = name;
        this.membershipType = membershipType;
        this.age = age;
        this.weight = weight;
        this.joinYear = joinYear;
    }

    public static GymMember random() {
        Random rand = new Random();
        int id = 10000 + rand.nextInt(90000);
        
        String[] names = {"张三", "李四", "王五", "赵六", "钱七", "孙八", "周九", "吴十", "郑十一", "陈十二"};
        String[] types = {"月卡会员", "季卡会员", "年卡会员", "VIP会员", "普通会员"};
        
        String name = names[rand.nextInt(names.length)];
        String type = types[rand.nextInt(types.length)];
        int age = 18 + rand.nextInt(43);           // 18-60岁
        double weight = 50 + rand.nextDouble() * 50; // 50-100kg
        int joinYear = 2018 + rand.nextInt(7);     // 2018-2024年
        
        return new GymMember(id, name, type, age, weight, joinYear);
    }

    public int getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getMembershipType() { return membershipType; }
    public int getAge() { return age; }
    public double getWeight() { return weight; }
    public int getJoinYear() { return joinYear; }

    @Override
    public String toString() {
        return String.format("GymMember[ID=%d, 姓名=%s, 类型=%s, 年龄=%d岁, 体重=%.1fkg, 加入年份=%d]",
                memberId, name, membershipType, age, weight, joinYear);
    }
}
