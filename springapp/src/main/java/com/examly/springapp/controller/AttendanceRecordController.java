package com.examly.springapp.controller;

import com.examly.springapp.model.AttendanceRecord;
import com.examly.springapp.service.AttendanceRecordService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/attendance-records")
public class AttendanceRecordController {

    private static final Logger logger = LoggerFactory.getLogger(AttendanceRecordController.class);
    private final AttendanceRecordService service;

    public AttendanceRecordController(AttendanceRecordService service) {
        this.service = service;
    }

    @GetMapping
    public List<AttendanceRecord> getAll() {
        logger.info("Fetching all attendance records");
        List<AttendanceRecord> records = service.getAll();
        logger.info("Found {} attendance records", records.size());
        return records;
    }

    @GetMapping("/{id}")
    public AttendanceRecord getById(@PathVariable Long id) {
        logger.info("Fetching attendance record with id: {}", id);
        AttendanceRecord record = service.getById(id);
        if (record != null) {
            logger.info("Found attendance record for employee id: {}", record.getEmployeeId());
        } else {
            logger.warn("Attendance record not found with id: {}", id);
        }
        return record;
    }

    @PostMapping
    public AttendanceRecord create(@RequestBody AttendanceRecord record) {
        logger.info("Creating attendance record for employee id: {}", record.getEmployeeId());
        AttendanceRecord savedRecord = service.save(record);
        logger.info("Attendance record created with id: {}", savedRecord.getId());
        return savedRecord;
    }
}