package org.example.kafkaconsumer;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConsumerController {

    @GetMapping("/receive")
    public String receive(@RequestParam String message) {
        System.out.println("Received: " + message);
        return "Received";
    }
}
