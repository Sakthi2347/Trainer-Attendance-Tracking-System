package com.examly.springapp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.repository.DailyAttendanceSummaryRepository;
import java.time.LocalDate;

@Service
public class DailyAttendanceSummaryServiceImpl implements DailyAttendanceSummaryService {

    private static final Logger logger = LoggerFactory.getLogger(DailyAttendanceSummaryServiceImpl.class);
    private final DailyAttendanceSummaryRepository repository;

    public DailyAttendanceSummaryServiceImpl(DailyAttendanceSummaryRepository repository) {
        this.repository = repository;
    }

    @Override
    public Page<DailyAttendanceSummary> getByEmployeeId(Long employeeId, Pageable pageable) {
        logger.debug("Executing: getByEmployeeId with id: {}", employeeId);
        Page<DailyAttendanceSummary> result = repository.findByEmployeeId(employeeId, pageable);
        logger.debug("Completed: getByEmployeeId - Found {} summaries", result.getTotalElements());
        return result;
    }

    @Override
    public Page<DailyAttendanceSummary> getByEmployeeCodeAndDateRange(String empCode, LocalDate startDate, LocalDate endDate, Pageable pageable) {
        logger.debug("Executing: getByEmployeeCodeAndDateRange for code: {} from {} to {}", empCode, startDate, endDate);
        Page<DailyAttendanceSummary> result = repository.findByEmpCodeAndDateRange(empCode, startDate, endDate, pageable);
        logger.debug("Completed: getByEmployeeCodeAndDateRange - Found {} summaries", result.getTotalElements());
        return result;
    }

    @Override
    public DailyAttendanceSummary save(DailyAttendanceSummary summary) {
        logger.debug("Executing: save");
        DailyAttendanceSummary savedSummary = repository.save(summary);
        logger.debug("Completed: save");
        return savedSummary;
    }
}