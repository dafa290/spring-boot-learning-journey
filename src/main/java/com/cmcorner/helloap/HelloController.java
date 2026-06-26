package com.cmcorner.helloap;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HelloController {

@GetMapping("/helloww")

public String sayHello() {
    return "hello, yowdssawdadaw!";

    
}

}