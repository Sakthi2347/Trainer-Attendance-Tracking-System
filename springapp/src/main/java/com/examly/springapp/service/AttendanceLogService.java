package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.AttendanceLog;

public interface AttendanceLogService {
    List<AttendanceLog> getAll();
    AttendanceLog getById(Long id);
    AttendanceLog save(AttendanceLog attendanceLog);
    AttendanceLog update(Long id, AttendanceLog attendanceLog);
}