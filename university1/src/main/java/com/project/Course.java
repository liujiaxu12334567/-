package com.project;

import java.util.Random;

public class Course {
    private int courseId;       // 课程ID (主关键字)
    private String courseName;  // 课程名称
    private String instructor;  // 授课教师
    private int credits;        // 学分
    private int capacity;       // 容量(人数)
    private int semester;       // 学期

    public Course(int courseId, String courseName, String instructor, int credits, int capacity, int semester) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.instructor = instructor;
        this.credits = credits;
        this.capacity = capacity;
        this.semester = semester;
    }

    // 随机生成课程对象
    public static Course random() {
        Random rand = new Random();
        int id = 10000 + rand.nextInt(90000);
        
        String[] names = {"数据结构", "算法设计", "操作系统", "计算机网络", "数据库原理", 
                         "软件工程", "人工智能", "机器学习", "编译原理", "计算机组成"};
        String[] instructors = {"张教授", "李教授", "王教授", "刘教授", "陈教授", 
                               "杨教授", "赵教授", "孙教授", "周教授", "吴教授"};
        
        String courseName = names[rand.nextInt(names.length)];
        String instructor = instructors[rand.nextInt(instructors.length)];
        int credits = 2 + rand.nextInt(3);
        int capacity = 30 + rand.nextInt(70);
        int semester = 1 + rand.nextInt(8);
        
        return new Course(id, courseName, instructor, credits, capacity, semester);
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public int getCredits() {
        return credits;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getSemester() {
        return semester;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + courseId +
                ", name='" + courseName + '\'' +
                ", instructor='" + instructor + '\'' +
                ", credits=" + credits +
                ", capacity=" + capacity +
                ", semester=" + semester + "}";
    }
}
