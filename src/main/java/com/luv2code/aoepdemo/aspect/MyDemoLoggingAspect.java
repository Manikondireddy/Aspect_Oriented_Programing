
package com.luv2code.aoepdemo.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyDemoLoggingAspect {

    @Before("execution(* execution(*add*(com.luv2code.aopdemo.Account))")
    public void beforeAdvice() {
        System.out.println("======>>> Executing @Before advice on method");
    }
}

