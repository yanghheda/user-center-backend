CREATE TABLE `user` (
                        `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID（分布式推荐雪花ID，自增仅演示）',
                        `user_id` varchar(64) NOT NULL COMMENT '业务用户ID',
                        `username` varchar(50) NOT NULL COMMENT '用户名（登录账号，唯一）',
                        `nickname` varchar(50) DEFAULT NULL COMMENT '用户昵称',
                        `password` varchar(100) NOT NULL COMMENT '密码（加密存储，如BCrypt）',
                        `phone` varchar(20) DEFAULT NULL COMMENT '手机号（支持国际号码）',
                        `email` varchar(100) DEFAULT NULL COMMENT '邮箱',
                        `avatar` varchar(255) DEFAULT NULL COMMENT '头像URL',
                        `gender` tinyint DEFAULT 0 COMMENT '性别：0-未知 1-男 2-女',
                        `birthday` date DEFAULT NULL COMMENT '生日',
                        `status` tinyint NOT NULL DEFAULT 1 COMMENT '账号状态：0-禁用 1-正常 2-锁定',
                        `user_role` tinyint NOT NULL DEFAULT 1 COMMENT '用户权限：0-超级管理员 1-普通用户 2-管理员',
                        `open_id` varchar(100) DEFAULT NULL COMMENT '第三方登录唯一标识（微信/QQ等）',
                        `last_login_time` datetime DEFAULT NULL COMMENT '最后登录时间',
                        `last_login_ip` varchar(50) DEFAULT NULL COMMENT '最后登录IP',
                        `is_deleted` tinyint NOT NULL DEFAULT 0 COMMENT '删除标识：0-未删除 1-已删除（软删除）',
                        `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                        `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                        PRIMARY KEY (`id`),
                        UNIQUE KEY `uk_user_id` (`user_id`) COMMENT '业务用户ID唯一索引',
                        UNIQUE KEY `uk_username` (`username`) COMMENT '用户名唯一索引',
                        UNIQUE KEY `uk_phone` (`phone`) COMMENT '手机号唯一索引',
                        UNIQUE KEY `uk_email` (`email`) COMMENT '邮箱唯一索引',
                        KEY `idx_status` (`status`) COMMENT '状态索引',
                        KEY `idx_is_deleted` (`is_deleted`) COMMENT '删除标识索引'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户中心-用户表';

INSERT INTO `user` (
    user_id,
    username,
    password,
    nickname,
    user_role,
    status,
    is_deleted
) VALUES (
             '1000000000000000001',
             'admin',
             '$2a$10$LAg1wWBW0wB/P1FaRpohXOd31hwYbBI4r8j9WpDSsTsKPLHxiHyEG',
             '超级管理员',
             0,  -- 你要求的用户类型：0=超级管理员
             1,  -- 账号状态：1=正常
             0   -- 软删除：0=未删除
         );