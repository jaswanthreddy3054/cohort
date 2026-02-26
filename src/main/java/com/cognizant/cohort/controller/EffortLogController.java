package com.cognizant.cohort.controller;

import com.cognizant.cohort.entity.EffortLog;
import com.cognizant.cohort.service.EffortLogService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/efforts")
public class EffortLogController {

    private final EffortLogService effortLogService;

    public EffortLogController(EffortLogService effortLogService) {
        this.effortLogService = effortLogService;
    }

    @GetMapping
    public ResponseEntity<List<EffortLog>> getAllEffortLogs() {
        return ResponseEntity.ok(effortLogService.getAllEffortLogs());
    }

    @PostMapping
    public ResponseEntity<EffortLog> createEffortLog(@RequestBody EffortLog effortLog) {
        return ResponseEntity.ok(effortLogService.saveEffortLog(effortLog));
    }
}