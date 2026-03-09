package com.example.attendance.service;

import com.example.attendance.AttendanceRepository;
import com.example.attendance.AttendanceStatus;
import com.example.attendance.model.Attendance;
import com.example.employee.EmployeeRepository;
import com.example.employee.model.Employee;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@Transactional
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;

    public AttendanceService(AttendanceRepository attendanceRepository,
                             EmployeeRepository employeeRepository) {
        this.attendanceRepository = attendanceRepository;
        this.employeeRepository = employeeRepository;
    }


    public Attendance markAttendance(String userId) {

        Employee employee = employeeRepository
                .findByUser_UserId(userId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        LocalDate today = LocalDate.now();

        // If already marked, just return existing record instead of failing
        return attendanceRepository
                .findByEmployee_User_UserIdAndAttendanceDate(userId, today)
                .orElseGet(() -> {
                    Attendance attendance = Attendance.builder()
                            .employee(employee)
                            .attendanceDate(today)
                            .checkInTime(LocalTime.now())
                            .status(AttendanceStatus.PENDING)
                            .build();
                    return attendanceRepository.save(attendance);
                });
    }


    public Attendance checkOut(String userId) {

        LocalDate today = LocalDate.now();

        Attendance attendance = attendanceRepository
                .findByEmployee_User_UserIdAndAttendanceDate(userId, today)
                .orElseThrow(() -> new RuntimeException("Attendance not found"));

        attendance.setCheckOutTime(LocalTime.now());

        return attendanceRepository.save(attendance);
    }


    public Attendance approveAttendance(Long attendanceId) {

        Attendance attendance = attendanceRepository.findById(attendanceId)
                .orElseThrow(() -> new RuntimeException("Attendance not found"));

        attendance.setStatus(AttendanceStatus.APPROVED);

        return attendanceRepository.save(attendance);
    }


    public List<Attendance> getPendingAttendance() {
        return attendanceRepository.findByStatus(AttendanceStatus.PENDING);
    }


    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }

    public List<Attendance> getEmployeeAttendance(String userId) {
        return attendanceRepository.findByEmployee_User_UserId(userId);
    }

    public boolean isAttendanceMarked(String userId) {

        LocalDate today = LocalDate.now();

        return attendanceRepository
                .findByEmployee_User_UserIdAndAttendanceDate(userId, today)
                .isPresent();
    }
}
