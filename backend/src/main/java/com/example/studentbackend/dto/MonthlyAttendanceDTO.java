package com.example.studentbackend.dto;

public class MonthlyAttendanceDTO {

    private String month;
    private Long count;

    public MonthlyAttendanceDTO(String month, Long count) {
        this.month = month;
        this.count = count;
    }

    public String getMonth() {
        return month;
    }

    public Long getCount() {
        return count;
    }
}
