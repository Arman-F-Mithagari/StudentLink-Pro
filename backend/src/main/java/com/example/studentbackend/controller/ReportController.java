package com.example.studentbackend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentbackend.dto.ReportSummaryDTO;
import com.example.studentbackend.service.ReportService;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.studentbackend.dto.DailyAttendanceDTO;
import com.example.studentbackend.dto.MonthlyAttendanceDTO;
import com.example.studentbackend.dto.DefaulterStudentDTO;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin("*")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/summary")
    public ReportSummaryDTO getSummary() {
        return reportService.getSummary();
    }

    @GetMapping("/monthly")
    public List<MonthlyAttendanceDTO> getMonthlyAttendance() {
        return reportService.getMonthlyAttendance();
    }

    @GetMapping("/daily")
    public List<DailyAttendanceDTO> getDailyAttendance() {
        return reportService.getDailyAttendance();
    }

    @GetMapping("/defaulters")
    public List<DefaulterStudentDTO> getDefaulters(
        @RequestParam(defaultValue = "75") double threshold) {
    return reportService.getDefaulters(threshold);
}
}