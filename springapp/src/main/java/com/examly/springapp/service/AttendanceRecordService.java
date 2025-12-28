package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.AttendanceRecord;

public interface AttendanceRecordService {
    List<AttendanceRecord> getAll();
    AttendanceRecord getById(Long id);
    AttendanceRecord save(AttendanceRecord record);
}