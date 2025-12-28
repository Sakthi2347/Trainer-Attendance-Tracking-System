package com.examly.springapp.controller;

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.service.AttendanceLogService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/attendancelogs")
public class AttendanceLogController {

    private static final Logger logger = LoggerFactory.getLogger(AttendanceLogController.class);
    private final AttendanceLogService attendanceLogService;

    public AttendanceLogController(AttendanceLogService attendanceLogService) {
        this.attendanceLogService = attendanceLogService;
    }

    @GetMapping
    public ResponseEntity<List<AttendanceLog>> getAll() {
        logger.info("Fetching all attendance logs");
        List<AttendanceLog> logs = attendanceLogService.getAll();
        logger.info("Found {} attendance logs", logs.size());
        return ResponseEntity.ok(logs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AttendanceLog> getById(@PathVariable("id") Long id) {
        logger.info("Fetching attendance log with id: {}", id);
        AttendanceLog log = attendanceLogService.getById(id);
        if (log != null) {
            logger.info("Found attendance log for employee: {}", log.getEmployeeCode());
            return ResponseEntity.ok(log);
        } else {
            logger.warn("Attendance log not found with id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<AttendanceLog> create(@Valid @RequestBody AttendanceLog attendanceLog) {
        logger.info("Creating attendance log for employee: {}", attendanceLog.getEmployeeCode());
        AttendanceLog savedLog = attendanceLogService.save(attendanceLog);
        logger.info("Attendance log created successfully with id: {}", savedLog.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(savedLog);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AttendanceLog> update(@PathVariable("id") Long id, @Valid @RequestBody AttendanceLog attendanceLog) {
        logger.info("Updating attendance log with id: {}", id);
        AttendanceLog updated = attendanceLogService.update(id, attendanceLog);
        if (updated != null) {
            logger.info("Attendance log updated successfully for employee: {}", updated.getEmployeeCode());
            return ResponseEntity.ok(updated);
        } else {
            logger.warn("Attendance log not found for update with id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }
}