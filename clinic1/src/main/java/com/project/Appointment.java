package com.project;

import java.util.Random;

public class Appointment {
    private int appointmentId;      // 预约ID (主关键字)
    private String patientName;     // 患者姓名
    private String doctorName;      // 医生姓名
    private String department;      // 科室
    private double fee;             // 费用
    private String appointmentDate; // 预约日期

    public Appointment(int appointmentId, String patientName, String doctorName, 
                      String department, double fee, String appointmentDate) {
        this.appointmentId = appointmentId;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.department = department;
        this.fee = fee;
        this.appointmentDate = appointmentDate;
    }

    // 随机生成预约对象
    public static Appointment random() {
        Random rand = new Random();
        int id = 10000 + rand.nextInt(90000);
        
        String[] patients = {"张三", "李四", "王五", "赵六", "钱七", "孙八", "周九", "吴十", "郑一", "陈二"};
        String[] doctors = {"刘医生", "陈医生", "杨医生", "黄医生", "周医生", 
                           "吴医生", "徐医生", "孙医生", "马医生", "朱医生"};
        String[] departments = {"内科", "外科", "儿科", "妇科", "骨科"};
        String[] dates = {"2024-01", "2024-02", "2024-03", "2024-04", "2024-05", 
                         "2024-06", "2024-07", "2024-08", "2024-09", "2024-10"};
        
        String patientName = patients[rand.nextInt(patients.length)];
        String doctorName = doctors[rand.nextInt(doctors.length)];
        String department = departments[rand.nextInt(departments.length)];
        double fee = 50.0 + rand.nextDouble() * 450.0;
        String appointmentDate = dates[rand.nextInt(dates.length)] + "-" + (10 + rand.nextInt(20));
        
        return new Appointment(id, patientName, doctorName, department, fee, appointmentDate);
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getDepartment() {
        return department;
    }

    public double getFee() {
        return fee;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "id=" + appointmentId +
                ", patient='" + patientName + '\'' +
                ", doctor='" + doctorName + '\'' +
                ", dept='" + department + '\'' +
                ", fee=" + String.format("%.2f", fee) +
                ", date='" + appointmentDate + "'}";
    }
}
