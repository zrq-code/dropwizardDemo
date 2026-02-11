package com.rick.module;

import com.google.inject.AbstractModule;
import com.rick.exception.GlobalExceptionHandler;
import org.apache.commons.lang3.time.DateUtils;

import javax.inject.Singleton;

public class CoreModule extends AbstractModule {

    // 构造器传入配置（从Application的run方法传递）
    public CoreModule() {
    }

    @Override
    protected void configure() {
        // 绑定配置类（单例，全局可用）
        bind(DateUtils.class).in(Singleton.class);
        bind(GlobalExceptionHandler.class).in(Singleton.class);
    }
}
