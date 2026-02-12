package com.rick;

import com.rick.entity.User;
import com.rick.module.InfrastructureModule;
import com.rick.module.UserModule;
import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;
import io.dropwizard.db.DataSourceFactory;
import io.dropwizard.hibernate.HibernateBundle;
import ru.vyarus.dropwizard.guice.GuiceBundle;

public class DropwizardDemoApplication extends Application<DropwizardDemoConfiguration> {

    // ===================== 1. 基础设施层组件（技术组件）=====================
    // HibernateBundle：归属基础设施层，提供数据库访问能力
    private final HibernateBundle<DropwizardDemoConfiguration> hibernateBundle =
            new HibernateBundle<>(User.class) {
                @Override
                public DataSourceFactory getDataSourceFactory(DropwizardDemoConfiguration configuration) {
                    // 从配置类获取数据库参数（配置中心化）
                    return configuration.getDatabase();
                }
            };

    // ===================== 2. GuiceBundle 初始化（分层注册模块）=====================
    // 核心：按「配置层 → 基础设施层 → 业务层」顺序注册，避免依赖时序问题
    private final GuiceBundle guiceBundle = GuiceBundle.builder()
            // 自动扫描：仅扫描 @Path、@Provider 等 JAX-RS 组件，避免过度扫描
            .enableAutoConfig(getClass().getPackage().getName())
            // 第一步：注册核心配置模块（提供配置数据）
            //.modules(new ConfigModule())
            // 第二步：注册基础设施模块（先注册，保证技术组件先初始化）
            .modules(new InfrastructureModule(hibernateBundle))
            // 第三步：注册业务模块（依赖基础设施层）
            .modules(new UserModule())
            // 可选：环境差异化配置（开发/测试/生产）
            //.disableModulesIn("prod") // 生产环境禁用测试模块
            .build();

    public static void main(final String[] args) throws Exception {
        new DropwizardDemoApplication().run(args);
    }

    @Override
    public String getName() {
        return "dropwizardDemo";
    }

    @Override
    public void initialize(final Bootstrap<DropwizardDemoConfiguration> bootstrap) {
        // 注册 Guice Bundle（非泛型版本可直接添加）
        bootstrap.addBundle(hibernateBundle);
        bootstrap.addBundle(guiceBundle);
    }

    @Override
    public void run(final DropwizardDemoConfiguration configuration,
                    final Environment environment) {
    }
}
