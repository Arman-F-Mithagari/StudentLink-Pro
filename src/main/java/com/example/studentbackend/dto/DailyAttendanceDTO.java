package com.example.studentbackend.dto;

public class DailyAttendanceDTO {

    private String date;
    private Long count;

    public DailyAttendanceDTO(String date, Long count) {
        this.date = date;
        this.count = count;
    }

    public String getDate() {
        return date;
    }

    public Long getCount() {
        return count;
    }
}
