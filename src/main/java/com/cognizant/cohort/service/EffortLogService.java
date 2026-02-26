package com.cognizant.cohort.service;

import com.cognizant.cohort.entity.EffortLog;
import com.cognizant.cohort.repository.EffortLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EffortLogService {

    private final EffortLogRepository effortLogRepository;

    public EffortLogService(EffortLogRepository effortLogRepository) {
        this.effortLogRepository = effortLogRepository;
    }

    public List<EffortLog> getAllEffortLogs() {
        return effortLogRepository.findAll();
    }

    public EffortLog saveEffortLog(EffortLog effortLog) {
        return effortLogRepository.save(effortLog);
    }
}