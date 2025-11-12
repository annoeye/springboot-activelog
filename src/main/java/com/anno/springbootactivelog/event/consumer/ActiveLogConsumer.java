package com.anno.springbootactivelog.event.consumer;

import com.anno.springbootactivelog.constant.KafkaTopics;
import com.anno.springbootactivelog.service.ActiveLogService;
import com.anno.springbootactivelog.service.dto.ActiveLogDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class ActiveLogConsumer {
    private final ActiveLogService activeLogService;

    @KafkaListener(
            topics = KafkaTopics.ACTIVE_LOG_TOPIC,
            groupId = "log-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(ActiveLogDto message) {
        log.info("✅ Consumer đã nhận được một ActiveLog:");
        log.info("   -> Người thực hiện: {}", message.getPerformedBy());
        log.info("   -> Mô tả: {}", message.getDescription());
        log.info("   -> Thời gian: {}", message.getCreatedAt());
        log.info("   -> Trạng thái: {}", message.getStatus());
        activeLogService.save(message);
        log.info("Thực hiện lưu thành công.");
    }
}
