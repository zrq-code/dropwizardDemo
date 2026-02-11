package com.rick;

import com.google.inject.Injector;
import com.rick.module.CoreModule;
import com.rick.module.UserModule;
import com.rick.resources.AppBinder;
import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;
import ru.vyarus.dropwizard.guice.GuiceBundle;

public class DropwizardDemoApplication extends Application<DropwizardDemoConfiguration> {

    // 关键修复：去掉泛型，直接创建 GuiceBundle 实例（低版本非泛型）
    private final GuiceBundle guiceBundle = GuiceBundle.builder()
            // 自动扫描当前包下的@Path、@Inject等注解的类（简化注册）
            //.enableAutoConfig(getClass().getPackage().getName())
            .modules(new UserModule())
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
        bootstrap.addBundle(guiceBundle);
    }

    @Override
    public void run(final DropwizardDemoConfiguration configuration,
                    final Environment environment) {
        // 从 Guice 容器获取 Resource 实例并注册到 Jersey
        final Injector injector = guiceBundle.getInjector();
        injector.createChildInjector(
                new CoreModule());
    }
}
