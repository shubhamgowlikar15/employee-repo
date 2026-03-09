package com.example.attendance.model;

import com.example.attendance.AttendanceStatus;
import com.example.employee.model.Employee;
import jakarta.persistence.*;
import lombok.*;
import com.example.user.model.User;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name ="attendance",
uniqueConstraints = @UniqueConstraint(name = "uk_employee_date", columnNames = {"userId", "attendanceDate"}))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Builder
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employee_id", nullable = false, foreignKey = @ForeignKey(name = "fk_attendance_employee"))
    private Employee employee;


    @Column(name = "attendanceDate")
    private LocalDate attendanceDate;

    @Column(name = "check_in_time")
    private LocalTime checkInTime;

    @Column(name = "check_out_time")
    private LocalTime checkOutTime;

    @Enumerated(EnumType.STRING)
    private AttendanceStatus status;

}
