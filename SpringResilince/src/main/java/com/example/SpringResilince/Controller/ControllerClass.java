package com.example.SpringResilince.Controller;

import com.example.SpringResilince.Service.ServiceClass;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class ControllerClass {

    @Autowired
    ServiceClass serviceClass;

    @GetMapping("/name")
    public String getAns(){
        return serviceClass.getName();

    }

}
