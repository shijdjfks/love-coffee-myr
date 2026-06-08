package com.giftledger.lovecoffeemyr.entity;

import lombok.Data;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Data  // Lombok 注解：自动生成 getter/setter、toString、equals、hashCode
@Entity // 标记这是一个 JPA 实体
@Table(name = "coffee_record") // 指定对应的数据库表名（默认是类名小写，这里显式指定）
public class CoffeeRecord {

    @Id // 主键
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 自增主键
    private Long id;

    @Column(nullable = false) // 非空约束
    private String name;           // 咖啡名称

    private String origin;         // 产地
    private String roastLevel;     // 烘焙度
    private String flavorNotes;    // 风味描述
    private Integer rating;        // 评分 1-10
    private String comment;        // 品鉴笔记

    @Column(name = "created_at")
    private LocalDateTime createdAt; // 创建时间

    // JPA 要求在插入前自动填充创建时间
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}