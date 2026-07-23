package com.Sethu.CodeClash.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TimeController {

    @GetMapping("/time")
    public Map<String, Long> getServerTime() {
        Map<String, Long> response = new HashMap<>();
        response.put("serverTime", System.currentTimeMillis());
        return response;
    }
}