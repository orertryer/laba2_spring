package laba;

import org.springframework.context.annotation.*;

@Configuration
@ComponentScan(basePackages = "laba")
@EnableAspectJAutoProxy(proxyTargetClass = true)
public class AppCfg {

    @Bean
    public DocFactory docFactory(DocObserver logger) {
        DocFactory factory = new DocFactory();
        factory.addObserver(logger);
        return factory;
    }

    @Bean
    public DocObserverLogger docObserverLogger() {
        return new DocObserverLogger();
    }

    @Bean
    public CommandExecutor commandExecutor() {
        return new CommandExecutor();
    }

}
