package com.rick.module;

import com.google.inject.AbstractModule;
import com.google.inject.binder.AnnotatedBindingBuilder;
import com.rick.DropwizardDemoConfiguration;
import io.dropwizard.hibernate.HibernateBundle;
import org.hibernate.SessionFactory;

import javax.inject.Singleton;

/**
 * 基础设施模块：管理数据库、Redis 等第三方技术组件
 */
public class InfrastructureModule extends AbstractModule {
    // 接收 HibernateBundle（技术组件）
    private final HibernateBundle<DropwizardDemoConfiguration> hibernateBundle;

    public InfrastructureModule(HibernateBundle<DropwizardDemoConfiguration> hibernateBundle) {
        this.hibernateBundle = hibernateBundle;
    }

    @Override
    protected void configure() {
        // 绑定 SessionFactory（核心：从 HibernateBundle 获取，单例）
        AnnotatedBindingBuilder<SessionFactory> sessionFactoryBinding = bind(SessionFactory.class);
        // 步骤2：设置单例作用域（in() 返回 void，单独调用）
        sessionFactoryBinding.in(Singleton.class);
        // 步骤3：绑定具体实例（toInstance() 返回 void，单独调用）
        sessionFactoryBinding.toInstance(hibernateBundle.getSessionFactory());

        // 后续可扩展：绑定 Redis 客户端、MQ 客户端等其他基础设施组件
        // bind(RedisClient.class).toInstance(redisClient).in(Singleton.class);
    }
}
