package com.project;

import java.util.Random;

public class OnlineCourse {
    private int courseId; // 主关键字
    private String courseName;
    private String instructor;
    private String category;
    private int duration; // 小时
    private double price;

    public OnlineCourse() {}

    public OnlineCourse(int courseId, String courseName, String instructor, String category, int duration, double price) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.instructor = instructor;
        this.category = category;
        this.duration = duration;
        this.price = price;
    }

    // 随机生成在线课程数据
    public static OnlineCourse random(Random rnd) {
        String[] courseNames = {"Java编程基础", "Python数据分析", "Web前端开发", "机器学习入门", "数据库设计", 
                              "算法与数据结构", "移动应用开发", "网络安全基础", "云计算技术", "人工智能应用"};
        String[] instructors = {"张教授", "李老师", "王博士", "刘专家", "陈工程师", 
                               "赵讲师", "钱导师", "孙研究员", "周顾问", "吴导师"};
        String[] categories = {"编程", "数据科学", "前端", "后端", "移动开发", "网络安全", "云计算", "AI"};

        return new OnlineCourse(
            rnd.nextInt(90000) + 10000, // 10000-99999
            courseNames[rnd.nextInt(courseNames.length)],
            instructors[rnd.nextInt(instructors.length)],
            categories[rnd.nextInt(categories.length)],
            rnd.nextInt(50) + 10, // 10-60小时
            100 + rnd.nextDouble() * 900 // 100-1000元
        );
    }

    // Getter和Setter方法
    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return String.format("课程ID:%-6d 名称:%-10s 讲师:%-6s 类别:%-6s 时长:%d小时 价格:%.1f元", 
                           courseId, courseName, instructor, category, duration, price);
    }
}