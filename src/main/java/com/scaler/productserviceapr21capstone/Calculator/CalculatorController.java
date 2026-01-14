package com.scaler.productserviceapr21capstone.Calculator;

import org.springframework.stereotype.Controller;

@Controller
public class CalculatorController
{
    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService)
    {
        this.calculatorService = calculatorService;
    }

    public int sum(int a, int b)
    {
        System.out.println("Controller Logic: Before addition");
        int result = calculatorService.add(a,b);
        System.out.println("Controller Logic: After addition");
        return result;
    }
}
