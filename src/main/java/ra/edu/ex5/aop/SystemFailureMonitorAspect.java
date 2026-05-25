package ra.edu.ex5.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Aspect
@Component
@Slf4j
public class SystemFailureMonitorAspect {

    @AfterThrowing(pointcut = "execution(public void ra.edu.ex5.service.OrderService.createOrder())", throwing = "exception")
    public void handleException(Exception exception) {
        String requestId = UUID.randomUUID().toString();
        MDC.put("requestId", requestId);
        log.error("System failure detected", exception);
        MDC.clear();
    }

}

