package com.app.controller;

import java.util.Collections;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.service.CounterService;

@RestController
@RequestMapping("/api/cities")
public class CounterController {
	
	private CounterService counterService;
	
    public CounterController(CounterService counterService) {
		super();
		this.counterService = counterService;
	}


	@GetMapping("/count")
    public ResponseEntity<Map<String, Integer>> countCitiesByLetter(@RequestParam("letter") String letter) {
        

       int count = counterService.countCitiesByLetter(letter);

        return ResponseEntity.ok(Collections.singletonMap("count",  count));
    }

}
