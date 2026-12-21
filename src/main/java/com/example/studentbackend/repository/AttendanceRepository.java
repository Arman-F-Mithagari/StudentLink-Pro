package com.example.studentbackend.repository;

import java.util.List;
import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.studentbackend.dto.MonthlyAttendanceDTO;
import org.springframework.data.repository.query.Param;
import com.example.studentbackend.entity.Attendance;

@Repository 
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

 List<Attendance> findByStudentId(Long studentId);
 List<Attendance> findByAttendanceDate(LocalDate attendanceDate);
 long countByStatus(String status);

@Query(value = """
    SELECT
        MONTHNAME(attendance_date) as month,
        COUNT(*) as count
    FROM attendance
    WHERE status = 'Present'
    GROUP BY MONTH(attendance_date),
             MONTHNAME(attendance_date)
    ORDER BY MONTH(attendance_date)
    """, nativeQuery = true)
List<Object[]> getMonthlyAttendance();

@Query(value = """
    SELECT
        attendance_date,
        COUNT(*)
    FROM attendance
    WHERE status = 'Present'
    GROUP BY attendance_date
    ORDER BY attendance_date
    """, nativeQuery = true)
List<Object[]> getDailyAttendance();


@Query(value = """
    SELECT
        s.id,
        s.name,
        s.email,
        s.course,
        (SUM(CASE WHEN a.status = 'Present' THEN 1 ELSE 0 END)
            * 100.0 / COUNT(*)) AS attendance_percentage
    FROM attendance a
    JOIN student s ON s.id = a.student_id
    GROUP BY s.id, s.name, s.email, s.course
    HAVING (
        SUM(CASE WHEN a.status = 'Present' THEN 1 ELSE 0 END)
        * 100.0 / COUNT(*)
    ) < :threshold
    ORDER BY attendance_percentage ASC
    """, nativeQuery = true)
List<Object[]> getDefaulters(@Param("threshold") double threshold);

 }

