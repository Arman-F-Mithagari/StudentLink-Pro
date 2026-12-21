package com.example.studentbackend.dto;

public class ReportSummaryDTO {

    private long totalStudents;
    private long totalAttendance;
    private long presentCount;
    private long absentCount;
    private double attendancePercentage;

    public ReportSummaryDTO(
            long totalStudents,
            long totalAttendance,
            long presentCount,
            long absentCount,
            double attendancePercentage) {

        this.totalStudents = totalStudents;
        this.totalAttendance = totalAttendance;
        this.presentCount = presentCount;
        this.absentCount = absentCount;
        this.attendancePercentage = attendancePercentage;
    }

    public long getTotalStudents() {
        return totalStudents;
    }

    public long getTotalAttendance() {
        return totalAttendance;
    }

    public long getPresentCount() {
        return presentCount;
    }

    public long getAbsentCount() {
        return absentCount;
    }

    public double getAttendancePercentage() {
        return attendancePercentage;
    }
}
