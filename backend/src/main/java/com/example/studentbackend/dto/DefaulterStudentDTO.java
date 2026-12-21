package com.example.studentbackend.dto;

public class DefaulterStudentDTO {

    private Long studentId;
    private String name;
    private String email;
    private String course;
    private double attendancePercentage;

    public DefaulterStudentDTO() {
    }

    public DefaulterStudentDTO(
            Long studentId,
            String name,
            String email,
            String course,
            double attendancePercentage) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.course = course;
        this.attendancePercentage = attendancePercentage;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getAttendancePercentage() {
        return attendancePercentage;
    }

    public void setAttendancePercentage(double attendancePercentage) {
        this.attendancePercentage = attendancePercentage;
    }
}
