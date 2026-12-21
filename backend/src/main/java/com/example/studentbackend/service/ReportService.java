package com.example.studentbackend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studentbackend.dto.ReportSummaryDTO;
import com.example.studentbackend.dto.DailyAttendanceDTO;
import com.example.studentbackend.dto.MonthlyAttendanceDTO;
import com.example.studentbackend.repository.AttendanceRepository;
import com.example.studentbackend.dto.DefaulterStudentDTO;
import java.util.List;
import com.example.studentbackend.repository.StudentRepository;

@Service
public class ReportService {

        @Autowired
        private StudentRepository studentRepository;

        @Autowired
        private AttendanceRepository attendanceRepository;

        public ReportSummaryDTO getSummary() {

                long totalStudents = studentRepository.count();

                long totalAttendance = attendanceRepository.count();

                long presentCount = attendanceRepository.countByStatus("Present");

                long absentCount = attendanceRepository.countByStatus("Absent");

                double percentage = 0;

                if (totalAttendance > 0) {
                        percentage = ((double) presentCount / totalAttendance) * 100;
                }

                return new ReportSummaryDTO(
                                totalStudents,
                                totalAttendance,
                                presentCount,
                                absentCount,
                                percentage);
        }

        public List<MonthlyAttendanceDTO> getMonthlyAttendance() {

                List<Object[]> results = attendanceRepository.getMonthlyAttendance();

                return results.stream()
                                .map(row -> new MonthlyAttendanceDTO(
                                                row[0].toString(),
                                                ((Number) row[1]).longValue()))
                                .toList();
        }

        public List<DailyAttendanceDTO> getDailyAttendance() {

                List<Object[]> results = attendanceRepository.getDailyAttendance();

                return results.stream()
                                .map(row -> new DailyAttendanceDTO(
                                                row[0].toString(),
                                                ((Number) row[1]).longValue()))
                                .toList();
        }

       
public List<DefaulterStudentDTO> getDefaulters(double threshold) {

    List<Object[]> results =
            attendanceRepository.getDefaulters(threshold);

    return results.stream()
            .map(row -> new DefaulterStudentDTO(
                    ((Number) row[0]).longValue(),
                    (String) row[1],
                    (String) row[2],
                    (String) row[3],
                    ((Number) row[4]).doubleValue()
            ))
            .toList();
}

}
