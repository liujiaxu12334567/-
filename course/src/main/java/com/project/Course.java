package com.project;

import java.util.Random;

public class Course {
    private int courseId; // 主关键字 (课程ID)
    private String name;
    private String teacher;
    private String department;
    private int credit; // 学分
    private int capacity; // 容量

    public Course(int courseId, String name, String teacher, String department, int credit, int capacity) {
        this.courseId = courseId;
        this.name = name;
        this.teacher = teacher;
        this.department = department;
        this.credit = credit;
        this.capacity = capacity;
    }

    public int getCourseId() { return courseId; }
    public String getName() { return name; }
    public String getTeacher() { return teacher; }
    public String getDepartment() { return department; }
    public int getCredit() { return credit; }
    public int getCapacity() { return capacity; }

    public void setCourseId(int courseId) { this.courseId = courseId; }
    public void setName(String name) { this.name = name; }
    public void setTeacher(String teacher) { this.teacher = teacher; }
    public void setDepartment(String department) { this.department = department; }
    public void setCredit(int credit) { this.credit = credit; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public static Course random(Random rnd) {
        int id = rnd.nextInt(9000) + 1000; // 1000-9999
        String[] teachers = {"王教授", "李教授", "张教授", "刘教授", "陈教授", "赵老师", "孙老师"};
        String teacher = teachers[rnd.nextInt(teachers.length)];
        String[] departments = {"计算机学院", "数学学院", "物理学院", "经管学院", "外语学院", "文学院"};
        String department = departments[rnd.nextInt(departments.length)];
        String[] subjects = {"数据结构", "算法设计", "操作系统", "数据库", "编译原理", "计算机网络", "软件工程", "人工智能"};
        String[] levels = {"基础", "进阶", "高级", "实践"};
        String name = levels[rnd.nextInt(levels.length)] + subjects[rnd.nextInt(subjects.length)];
        int credit = 2 + rnd.nextInt(4); // 2-5学分
        int capacity = 30 + rnd.nextInt(71); // 30-100人
        return new Course(id, name, teacher, department, credit, capacity);
    }

    @Override
    public String toString() {
        return String.format("Course{id=%d, name='%s', teacher='%s', dept='%s', credit=%d, capacity=%d}",
                courseId, name, teacher, department, credit, capacity);
    }
}
