package com.amogh.portwatch.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.amogh.portwatch.model.PortStatus;
import com.amogh.portwatch.service.PortWatchService;

@RestController
@RequestMapping("/api")

public class PortWatchController {

    private final PortWatchService service;

    public PortWatchController(PortWatchService service){
        this.service=service;
    }

    @GetMapping("/check")
    public PortStatus check(@RequestParam int portNumber){
        String status=service.isUp(portNumber) ? "UP" : "DOWN";
        return new PortStatus(portNumber , status);
    }



}
