package laba;

import org.springframework.context.annotation.*;

@Configuration
@ComponentScan(basePackages = "laba")
@EnableAspectJAutoProxy(proxyTargetClass = true)
public class AppCfg {

}
