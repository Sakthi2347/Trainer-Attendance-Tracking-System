package com.examly.springapp.service;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.AttendanceRecord;
import com.examly.springapp.repository.AttendanceRecordRepository;

@Service
public class AttendanceRecordServiceImpl implements AttendanceRecordService {

    private static final Logger logger = LoggerFactory.getLogger(AttendanceRecordServiceImpl.class);
    private final AttendanceRecordRepository repository;

    public AttendanceRecordServiceImpl(AttendanceRecordRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<AttendanceRecord> getAll() {
        logger.debug("Executing: getAll");
        List<AttendanceRecord> records = repository.findAll();
        logger.debug("Completed: getAll - Found {} records", records.size());
        return records;
    }

    @Override
    public AttendanceRecord getById(Long id) {
        logger.debug("Executing: getById with id: {}", id);
        AttendanceRecord record = repository.findById(id).orElse(null);
        logger.debug("Completed: getById");
        return record;
    }

    @Override
    public AttendanceRecord save(AttendanceRecord record) {
        logger.debug("Executing: save");
        AttendanceRecord savedRecord = repository.save(record);
        logger.debug("Completed: save");
        return savedRecord;
    }
}