package com.project;

import java.util.Random;

public class Employee {
    private int employeeId; // 主关键字 (员工编号)
    private String name;
    private String gender;
    private int age;
    private String department;
    private double salary;

    public Employee(int employeeId, String name, String gender, int age, String department, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    public int getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    public String getGender() { return gender; }
    public int getAge() { return age; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    public void setEmployeeId(int employeeId) { this.employeeId = employeeId; }
    public void setName(String name) { this.name = name; }
    public void setGender(String gender) { this.gender = gender; }
    public void setAge(int age) { this.age = age; }
    public void setDepartment(String department) { this.department = department; }
    public void setSalary(double salary) { this.salary = salary; }

    public static Employee random(Random rnd) {
        int employeeId = rnd.nextInt(900000) + 100000; // 100000-999999
        String[] firstNames = {"张", "王", "李", "刘", "陈", "杨", "赵", "黄", "周", "吴"};
        String[] lastNames = {"明", "芳", "强", "丽", "涛", "静", "磊", "敏", "军", "洋"};
        String name = firstNames[rnd.nextInt(firstNames.length)] + lastNames[rnd.nextInt(lastNames.length)];
        String[] genders = {"男", "女"};
        String gender = genders[rnd.nextInt(genders.length)];
        int age = rnd.nextInt(30) + 25; // 25-54岁
        String[] departments = {"人力资源部", "财务部", "技术部", "市场部", "销售部", "研发部"};
        String department = departments[rnd.nextInt(departments.length)];
        double salary = 5000.0 + rnd.nextDouble() * 15000.0; // 5000.0-20000.0
        return new Employee(employeeId, name, gender, age, department, Math.round(salary * 100.0) / 100.0);
    }

    @Override
    public String toString() {
        return String.format("Employee{employeeId=%d, name='%s', gender='%s', age=%d, department='%s', salary=%.2f}",
                employeeId, name, gender, age, department, salary);
    }
}