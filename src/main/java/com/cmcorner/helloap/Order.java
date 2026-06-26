package com.cmcorner.helloap;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Order {

@GetMapping("/order")

    public String order(@RequestParam String item) {
        return "You have ordered: " + item + "Has Been Received!";
    }
}