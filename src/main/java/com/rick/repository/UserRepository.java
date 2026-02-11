package com.rick.repository;

public class UserRepository {
    public String find(Long id) {
        return "user_" + id; // 模拟数据库查询
    }
}
