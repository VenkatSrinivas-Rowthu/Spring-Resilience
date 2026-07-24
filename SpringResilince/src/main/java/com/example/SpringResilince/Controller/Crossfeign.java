package com.example.SpringResilince.Controller;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(value = "cross", url = "http://localhost:8901")
@Service
public interface Crossfeign {
    @GetMapping("/secondname")
    String getSecondName();
}
