package com.example.Calculator.Service;


import org.springframework.stereotype.Service;

@Service
public class CalculateService {

    public double add(double a, double b){
        return a+b;
    }

    public double subtract(double a, double b){
        return a-b;
    }

    public double multiply(double a, double b){
        return a*b;
    }

    public double division(double a, double b) {
        return a/b;
    }
}
