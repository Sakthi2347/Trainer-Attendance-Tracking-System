package com.examly.springapp.controller;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.service.DailyAttendanceSummaryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/daily-summary")
public class DailyAttendanceSummaryController {

    private static final Logger logger = LoggerFactory.getLogger(DailyAttendanceSummaryController.class);
    private final DailyAttendanceSummaryService service;

    public DailyAttendanceSummaryController(DailyAttendanceSummaryService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public DailyAttendanceSummary create(@RequestBody DailyAttendanceSummary summary) {
        logger.info("Creating daily attendance summary for employee: {}", summary.getEmployeeCode());
        DailyAttendanceSummary savedSummary = service.save(summary);
        logger.info("Daily attendance summary created with id: {}", savedSummary.getId());
        return savedSummary;
    }

    @GetMapping("/employee/{id}")
    public Page<DailyAttendanceSummary> getByEmployeeId(
            @PathVariable Long id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        logger.info("Fetching attendance summaries for employee id: {} (page: {}, size: {})", id, page, size);
        Pageable pageable = PageRequest.of(page, size);
        Page<DailyAttendanceSummary> result = service.getByEmployeeId(id, pageable);
        logger.info("Found {} summaries for employee id: {}", result.getTotalElements(), id);
        return result;
    }

    @GetMapping("/employee/code/{empCode}")
    public Page<DailyAttendanceSummary> getByEmployeeCodeAndDateRange(
            @PathVariable String empCode,
            @RequestParam String startDate,
            @RequestParam String endDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        logger.info("Fetching attendance summaries for employee: {} from {} to {} (page: {}, size: {})", empCode, startDate, endDate, page, size);
        Pageable pageable = PageRequest.of(page, size);
        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);
        Page<DailyAttendanceSummary> result = service.getByEmployeeCodeAndDateRange(empCode, start, end, pageable);
        logger.info("Found {} summaries for employee: {} in date range", result.getTotalElements(), empCode);
        return result;
    }
}