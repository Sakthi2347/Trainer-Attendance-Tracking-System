package com.examly.springapp.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.repository.AttendanceLogRepository;

@Service
public class AttendanceLogServiceImpl implements AttendanceLogService {

    private static final Logger logger = LoggerFactory.getLogger(AttendanceLogServiceImpl.class);
    private final AttendanceLogRepository attendanceLogRepository;

    public AttendanceLogServiceImpl(AttendanceLogRepository attendanceLogRepository) {
        this.attendanceLogRepository = attendanceLogRepository;
    }

    @Override
    public List<AttendanceLog> getAll() {
        logger.debug("Executing: getAll");
        List<AttendanceLog> logs = attendanceLogRepository.findAll();
        logger.debug("Completed: getAll - Found {} logs", logs.size());
        return logs;
    }

    @Override
    public AttendanceLog getById(Long id) {
        logger.debug("Executing: getById with id: {}", id);
        AttendanceLog log = attendanceLogRepository.findById(id).orElse(null);
        logger.debug("Completed: getById");
        return log;
    }

    @Override
    public AttendanceLog save(AttendanceLog attendanceLog) {
        logger.debug("Executing: save");
        AttendanceLog savedLog = attendanceLogRepository.save(attendanceLog);
        logger.debug("Completed: save");
        return savedLog;
    }

    @Override
    public AttendanceLog update(Long id, AttendanceLog attendanceLog) {
        logger.debug("Executing: update with id: {}", id);
        if (attendanceLogRepository.existsById(id)) {
            attendanceLog.setId(id);
            AttendanceLog updatedLog = attendanceLogRepository.save(attendanceLog);
            logger.debug("Completed: update");
            return updatedLog;
        }
        logger.debug("Completed: update - Log not found");
        return null;
    }
}