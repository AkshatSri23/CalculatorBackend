package com.example.Calculator.Controller;


import com.example.Calculator.Service.CalculateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calculate")
public class CalculateController {

    private CalculateService service;

    public CalculateController(CalculateService service){
        this.service=service;
    }

    @GetMapping("/add")
    public ResponseEntity<String> add(@RequestParam double a, @RequestParam double b){
        double result= service.add(a,b);

        return ResponseEntity.status(200)
                .body(a+" + "+b +" = "+result);
    }

    @GetMapping("/subtract")
    public ResponseEntity<String> subtract(@RequestParam double a, @RequestParam double b){
        double result= service.subtract(a,b);

        return ResponseEntity.status(200)
                .body(a+" - "+b +" = "+result);
    }

    @GetMapping("/multiply")
    public ResponseEntity<String> multiply(@RequestParam double a, @RequestParam double b){
        double result= service.multiply(a,b);

        return ResponseEntity.status(200)
                .body(a+" * "+b +" = "+result);
    }

    @GetMapping("/division")
    public ResponseEntity<String> division(@RequestParam double a, @RequestParam double b) {

        if(b==0)
            throw new ArithmeticException("Division by zero is not possible");

        double result= service.division(a,b);

        return ResponseEntity.status(200)
                .body(a+" / "+b +" = "+result);
    }

}
