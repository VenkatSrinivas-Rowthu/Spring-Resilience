package com.example.SpringResilince.Service;

import com.example.SpringResilince.Controller.Crossfeign;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ServiceClass {
    @Autowired
    Crossfeign crossfeign;
    Logger log = (Logger) LoggerFactory.getLogger(ServiceClass.class);

    @Retry(name = "name")
    @CircuitBreaker(name = "nameCircuit",fallbackMethod = "fallBackgetname")

    public String getName(){

        log.info("Inside First name method");
        String firstname = "Srinivas";
         String   secondName = crossfeign.getSecondName();


        return firstname+secondName;
    }

    public String fallBackgetname(Exception e){
        log.info("inside fallback method");
        return "sairam";
    }
}
