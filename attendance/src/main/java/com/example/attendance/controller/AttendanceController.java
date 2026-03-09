package com.example.attendance.controller;

import com.example.attendance.model.Attendance;
import com.example.attendance.service.AttendanceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @GetMapping("/check/{userId}")
    public String checkAttendance(@PathVariable String userId) {

        boolean marked = attendanceService.isAttendanceMarked(userId);

        if (marked) {
            return "Attendance already marked today";
        } else {
            return "Attendance not marked today";
        }
    }


    // Employee marks attendance
    @PostMapping("/mark/{userId}")
    public Attendance mark(@PathVariable String userId) {
        return attendanceService.markAttendance(userId);
    }

    // Employee check-out
    @PutMapping("/checkout/{userId}")
    public Attendance checkout(@PathVariable String userId) {
        return attendanceService.checkOut(userId);
    }

    // Admin approves
    @PutMapping("/approve/{attendanceId}")
    public Attendance approve(@PathVariable Long attendanceId) {
        return attendanceService.approveAttendance(attendanceId);
    }

    // View pending
    @GetMapping("/pending")
    public List<Attendance> pending() {
        return attendanceService.getPendingAttendance();
    }

    // View all (admin)
    @GetMapping("/all")
    public List<Attendance> all() {
        return attendanceService.getAllAttendance();
    }

    // Employee history
    @GetMapping("/history/{userId}")
    public List<Attendance> history(@PathVariable String userId) {
        return attendanceService.getEmployeeAttendance(userId);
    }
}
