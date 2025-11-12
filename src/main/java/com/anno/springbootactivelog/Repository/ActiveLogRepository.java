package com.anno.springbootactivelog.Repository;

import com.anno.springbootactivelog.model.entity.ActiveLog;
import com.anno.springbootactivelog.service.dto.ActiveLogDto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ActiveLogRepository extends JpaRepository<ActiveLog, UUID> {
}
