package com.rick.mapper;

import com.rick.dto.UserDTO;
import com.rick.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "guice") // 支持 Guice 注入，可选
public interface UserMapper {

    @Mapping(target = "createTime", expression = "java(formatTime(user.getCreateTime()))")
    @Mapping(target = "updateTime", expression = "java(formatTime(user.getUpdateTime()))")
    UserDTO toDTO(User user);

    // DTO → Entity（忽略日期字段，由 JPA 自动填充）
    @Mapping(target = "createTime", ignore = true)
    @Mapping(target = "updateTime", ignore = true)
    User toEntity(UserDTO dto);

    // 默认工具方法：日期格式化
    default String formatTime(LocalDateTime time) {
        if (time == null) return null;
        return time.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}
