package com.anno.springbootactivelog.service.impl;

import com.anno.springbootactivelog.Repository.ActiveLogRepository;
import com.anno.springbootactivelog.model.entity.ActiveLog;
import com.anno.springbootactivelog.service.ActiveLogService;
import com.anno.springbootactivelog.service.dto.ActiveLogDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ActiveLogImpl implements ActiveLogService {
    private final ActiveLogRepository activeLogRepository;

    @Override
    public void save(ActiveLogDto message) {
        ActiveLog activeLog = new ActiveLog();
        activeLog.setName(message.getStatus());
        activeLog.setPerformedBy(message.getPerformedBy());
        activeLog.setCreatedAt(message.getCreatedAt());
        activeLog.setDescription(message.getDescription());
        activeLog.setTargetID(message.getTargetID());
        activeLogRepository.save(activeLog);
    }
}