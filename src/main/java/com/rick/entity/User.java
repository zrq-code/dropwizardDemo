package com.rick.entity;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "t_user") // PostgreSQL 表名/字段名默认小写，建议统一用小写
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // PostgreSQL 10+ 支持自增（IDENTITY）
    private Long id;

    @Column(name = "username", nullable = false, length = 50)
    private String username;

    @Column(name = "email", unique = true, length = 100)
    private String email;

    @Column(name = "create_time", updatable = false) // 创建时间不允许更新
    private LocalDateTime createTime;

    @Column(name = "update_time")
    private LocalDateTime updateTime;

    @PrePersist
    public void prePersist() {
        LocalDateTime now = LocalDateTime.now();
        this.createTime = now;
        this.updateTime = now;
    }

    @PreUpdate
    public void preUpdate() {
        this.updateTime = LocalDateTime.now();
    }
}
