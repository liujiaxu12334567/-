package com.project;

import java.util.Random;

public class Student {
    private int studentId; // 主关键字 (学号)
    private String name;
    private String gender;
    private int age;
    private String major;
    private double gpa;

    public Student(int studentId, String name, String gender, int age, String major, double gpa) {
        this.studentId = studentId;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.major = major;
        this.gpa = gpa;
    }

    public int getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getGender() { return gender; }
    public int getAge() { return age; }
    public String getMajor() { return major; }
    public double getGpa() { return gpa; }

    public void setStudentId(int studentId) { this.studentId = studentId; }
    public void setName(String name) { this.name = name; }
    public void setGender(String gender) { this.gender = gender; }
    public void setAge(int age) { this.age = age; }
    public void setMajor(String major) { this.major = major; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    public static Student random(Random rnd) {
        int studentId = rnd.nextInt(900000) + 100000; // 100000-999999
        String[] firstNames = {"张", "王", "李", "刘", "陈", "杨", "赵", "黄", "周", "吴"};
        String[] lastNames = {"明", "芳", "强", "丽", "涛", "静", "磊", "敏", "军", "洋"};
        String name = firstNames[rnd.nextInt(firstNames.length)] + lastNames[rnd.nextInt(lastNames.length)];
        String[] genders = {"男", "女"};
        String gender = genders[rnd.nextInt(genders.length)];
        int age = rnd.nextInt(5) + 18; // 18-22岁
        String[] majors = {"计算机科学与技术", "软件工程", "电子信息工程", "通信工程", "自动化", "数学与应用数学"};
        String major = majors[rnd.nextInt(majors.length)];
        double gpa = 2.0 + rnd.nextDouble() * 3.0; // 2.0-5.0
        return new Student(studentId, name, gender, age, major, Math.round(gpa * 100.0) / 100.0);
    }

    @Override
    public String toString() {
        return String.format("Student{studentId=%d, name='%s', gender='%s', age=%d, major='%s', gpa=%.2f}",
                studentId, name, gender, age, major, gpa);
    }
}