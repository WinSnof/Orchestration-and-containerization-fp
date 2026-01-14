package org.template.orchestrationandcontainerizationfp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class SentimentController {

    @GetMapping("/sentiment")
    public Map<String, String> analyze(@RequestParam String text) {
        String result = text.toLowerCase()
                .contains("hello") ? "positive" : "neutral";
        return Map.of("sentiment", result);
    }
}
