package com.example.studentbackend.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentbackend.entity.Attendance;
import com.example.studentbackend.service.AttendanceService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin(origins = "*")
public class AttendanceController {
    @Autowired
    private AttendanceService attendanceService;

    // @PostMapping
    // public Attendance saveAttendance(
    // @RequestBody Attendance attendance) {

    // return attendanceService.saveAttendance(attendance);
    // }
    @PostMapping
    public Attendance saveAttendance(
            @RequestBody Attendance attendance) {

        System.out.println("========== RECEIVED ==========");
        System.out.println("Student ID = " + attendance.getStudentId());
        System.out.println("Date = " + attendance.getAttendanceDate());
        System.out.println("Status = " + attendance.getStatus());

        Attendance saved = attendanceService.saveAttendance(attendance);

        System.out.println("========== SAVED ==========");
        System.out.println("ID = " + saved.getId());

        return saved;
    }

    @GetMapping
    public List<Attendance> getAllAttendance() {

        return attendanceService.getAllAttendance();
    }

    @GetMapping("/student/{studentid}")
    public List<Attendance> getAttendanceByStudentId(
            @PathVariable Long studentid) {
        return attendanceService.getAttendanceByStudentId(studentid);
    }

    @DeleteMapping("/{id}")
    public void deleteAttendance(@PathVariable Long id) {
        attendanceService.deleteAttendance(id);
    }

    @PutMapping("/{id}")
    public Attendance updateAttendance(
            @PathVariable Long id,
            @RequestBody Attendance attendance) {

        Attendance existing =
            attendanceService.getAttendanceById(id);

        existing.setStatus(
                attendance.getStatus());

       return attendanceService.saveAttendance(existing);
    }

    @GetMapping("/date/{date}")
    public List<Attendance> getAttendanceByDate(
            @PathVariable String date) {
        return attendanceService
                .getAttendanceByDate(
                        LocalDate.parse(date));
    }

}
