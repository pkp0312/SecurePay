package com.securepay.gatewayserver.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Mono;

@RestController 
public class ControllerClass {

    @GetMapping("/contactSupport")
    public Mono<String> contactSupport()
    {
        return Mono.just("Error Occurred while trying to call the service instance");
    }

}
