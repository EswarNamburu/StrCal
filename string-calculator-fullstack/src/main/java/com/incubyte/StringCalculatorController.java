package com.incubyte;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/calculator")
@CrossOrigin(origins = "*")
public class StringCalculatorController {

    @Autowired
    private StringCalculatorService stringCalculatorService;

    @PostMapping(value = "/add", consumes = "text/plain")
    public ResponseEntity<Map<String, Object>> add(@RequestBody String numbers) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            int result = stringCalculatorService.add(numbers);
            response.put("result", result);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            response.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        } catch (Exception e) {
            response.put("error", "Invalid input format");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }
}