package com.project;

import java.util.Random;

public class Student {
    private int studentId; // 主关键字 (学号)
    private String name;
    private String major;
    private int age;
    private double gpa; // 绩点 (0.0-4.0)
    private String className; // 班级

    public Student(int studentId, String name, String major, int age, double gpa, String className) {
        this.studentId = studentId;
        this.name = name;
        this.major = major;
        this.age = age;
        this.gpa = gpa;
        this.className = className;
    }

    public int getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getMajor() { return major; }
    public int getAge() { return age; }
    public double getGpa() { return gpa; }
    public String getClassName() { return className; }

    public void setStudentId(int studentId) { this.studentId = studentId; }
    public void setName(String name) { this.name = name; }
    public void setMajor(String major) { this.major = major; }
    public void setAge(int age) { this.age = age; }
    public void setGpa(double gpa) { this.gpa = gpa; }
    public void setClassName(String className) { this.className = className; }

    public static Student random(Random rnd) {
        int id = rnd.nextInt(90000) + 10000; // 10000-99999
        String[] surnames = {"张", "王", "李", "刘", "陈", "杨", "赵", "黄", "周", "吴"};
        String[] names = {"伟", "芳", "娜", "秀英", "敏", "静", "丽", "强", "磊", "军"};
        String name = surnames[rnd.nextInt(surnames.length)] + names[rnd.nextInt(names.length)];
        String[] majors = {"计算机科学", "软件工程", "数据科学", "人工智能", "网络工程", "信息安全"};
        String major = majors[rnd.nextInt(majors.length)];
        int age = 18 + rnd.nextInt(6); // 18-23
        double gpa = 2.0 + rnd.nextDouble() * 2.0; // 2.0-4.0
        String className = "CS" + (2020 + rnd.nextInt(4)) + "-" + (1 + rnd.nextInt(10));
        return new Student(id, name, major, age, Math.round(gpa * 100.0) / 100.0, className);
    }

    @Override
    public String toString() {
        return String.format("Student{id=%d, name='%s', major='%s', age=%d, gpa=%.2f, class='%s'}",
                studentId, name, major, age, gpa, className);
    }
}
