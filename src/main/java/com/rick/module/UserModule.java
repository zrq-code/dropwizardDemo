package com.rick.module;

import com.google.inject.AbstractModule;
import com.rick.repository.UserRepository;
import com.rick.resources.UserResource;
import com.rick.service.UserService;
import com.rick.service.UserServiceImpl;

import javax.inject.Singleton;

public class UserModule extends AbstractModule {

    @Override
    protected void configure() {
        // 接口绑定实现（面向接口编程）
        bind(UserService.class).to(UserServiceImpl.class).in(Singleton.class);
        // 数据层（单例）
        bind(UserRepository.class).in(Singleton.class);
        // 资源层（无需单例，Jersey会托管）
        bind(UserResource.class);
    }
}
