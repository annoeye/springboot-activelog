package com.anno.springbootactivelog.service.dto;

import com.anno.springbootactivelog.model.enums.ActiveStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ActiveLogDto {
    List<String> targetID;
    String description;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime createdAt;
    @Enumerated(EnumType.STRING)
    String performedBy;
    @Enumerated(EnumType.STRING)
    ActiveStatus status;
}
