package com.example.CrossMicroService_resilience.Controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
public class SecondName {
    Logger log = (Logger) LoggerFactory.getLogger(SecondName.class);

    @GetMapping("/secondname")
    public String secondName() {

    log.info("Inside Second Name Class");
        return "Venkat";
    }


}
