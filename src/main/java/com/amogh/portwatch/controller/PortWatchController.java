package com.amogh.portwatch.controller;


import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.amogh.portwatch.model.PortStatus;
import com.amogh.portwatch.service.PortWatchService;

@RestController
@RequestMapping("/api")

public class PortWatchController {


    private final PortWatchService service;

    private final List<Integer> ports;

    public PortWatchController(PortWatchService service , @Value("${portwatch.ports}") List<Integer> ports){
        this.service=service;
        this.ports=ports;
    }

    @GetMapping("/check")
    public PortStatus check(@RequestParam int portNumber){
        if(portNumber<1 || portNumber>65535){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST , "Invalid port number");
        }
        String status=service.isUp(portNumber) ? "UP" : "DOWN";
        return new PortStatus(portNumber , status);
    }

    @GetMapping("/services")
    public List<PortStatus> portList(){
        List<PortStatus>  result=new ArrayList<>();
        for(int ele : ports){
            result.add(check(ele));

        }
        return result;

    }



}
