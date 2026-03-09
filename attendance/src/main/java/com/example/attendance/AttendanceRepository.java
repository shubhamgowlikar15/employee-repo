package com.example.attendance;

import com.example.attendance.model.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.time.LocalDate;

import java.util.List;
import java.util.Optional;


public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    Optional<Attendance> findByEmployee_User_UserIdAndAttendanceDate(String userId, LocalDate date);

    List<Attendance> findByStatus(AttendanceStatus status);

    List<Attendance> findByEmployee_User_UserId(String userId);


//    List<Attendance> findByAttendanceDate(LocalDate d);
//
//    Optional<Object> findByUser_UserIdAndAttendanceDate(String userId, LocalDate today);
}

