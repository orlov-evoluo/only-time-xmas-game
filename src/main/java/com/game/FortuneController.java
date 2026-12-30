package com.game;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/fortunes")
public class FortuneController {

    private final FortuneService fortuneService;

    public FortuneController(FortuneService fortuneService) {
        this.fortuneService = fortuneService;
    }

    @GetMapping
    public List<Fortune> all(@RequestParam(defaultValue = "ru") String lang) {
        return fortuneService.all(lang);
    }

    @GetMapping("/random")
    public Fortune random(@RequestParam(defaultValue = "ru") String lang) {
        return fortuneService.random(lang);
    }

    @GetMapping("/{id}")
    public Fortune byId(@PathVariable int id, @RequestParam(defaultValue = "ru") String lang) {
        return fortuneService.byId(id, lang);
    }
}
