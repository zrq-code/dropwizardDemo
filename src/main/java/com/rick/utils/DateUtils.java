package com.rick.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateUtils {
    // 全局通用的日期格式化器
    private static final DateTimeFormatter DEFAULT_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // 获取当前时间（格式化后）
    public String getCurrentTime() {
        return LocalDateTime.now().format(DEFAULT_FORMATTER);
    }

    // 格式化指定时间
    public String formatTime(LocalDateTime time) {
        return time == null ? "" : time.format(DEFAULT_FORMATTER);
    }

    // 解析字符串为 LocalDateTime
    public LocalDateTime parseTime(String timeStr) {
        if (timeStr == null || timeStr.isEmpty()) {
            return null;
        }
        return LocalDateTime.parse(timeStr, DEFAULT_FORMATTER);
    }
}
