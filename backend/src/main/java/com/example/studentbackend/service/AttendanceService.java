package com.example.studentbackend.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studentbackend.entity.Attendance;
import com.example.studentbackend.repository.AttendanceRepository;

@Service
public class AttendanceService {
    @Autowired
    private AttendanceRepository attendanceRepository;

    // public Attendance saveAttendance(Attendance attendance) {
    // return attendanceRepository.save(attendance);
    // }
    public Attendance saveAttendance(Attendance attendance) {

        System.out.println("SAVING TO DB");

        Attendance saved = attendanceRepository.save(attendance);

        System.out.println("SAVED ID = " + saved.getId());

        return saved;
    }

    public Attendance getAttendanceById(Long id) {

        return attendanceRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Attendance not found"));
    }

    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }

    public List<Attendance> getAttendanceByStudentId(
            Long studentId) {

        return attendanceRepository.findByStudentId(studentId);
    }

    public void deleteAttendance(Long id) {
        attendanceRepository.deleteById(id);
    }

    public List<Attendance> getAttendanceByDate(
            LocalDate attendanceDate) {
        return attendanceRepository
                .findByAttendanceDate(attendanceDate);
    }

}
