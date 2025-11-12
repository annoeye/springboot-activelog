package com.anno.springbootactivelog.model.entity;

import com.anno.springbootactivelog.converter.StringListConverter;
import com.anno.springbootactivelog.model.base.IdentityOnly;
import com.anno.springbootactivelog.model.enums.ActiveStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "active_log")
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ActiveLog extends IdentityOnly {

    String performedBy;
    @Convert(converter = StringListConverter.class)
    List<String> targetID;

    String description;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime createdAt;
}
