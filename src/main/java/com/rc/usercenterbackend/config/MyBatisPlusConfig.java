package com.rc.usercenterbackend.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.baomidou.mybatisplus.core.incrementer.DefaultIdentifierGenerator;
import com.baomidou.mybatisplus.core.incrementer.IdentifierGenerator;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyBatisPlusConfig implements MetaObjectHandler {

    // 3.5.15 官方默认雪花算法生成器
    @Bean
    public IdentifierGenerator identifierGenerator() {
        return DefaultIdentifierGenerator.getInstance();
    }

    // 🔥 唯一核心作用：插入数据时，自动给 userId 赋值雪花ID
    @Override
    public void insertFill(MetaObject metaObject) {
        this.strictInsertFill(
                metaObject,
                "userId",       // 你的实体字段名
                String.class,   // 字段类型（VARCHAR 对应 String）
                identifierGenerator().nextId(null).toString()
        );
    }

    @Override
    public void updateFill(MetaObject metaObject) {}
}
