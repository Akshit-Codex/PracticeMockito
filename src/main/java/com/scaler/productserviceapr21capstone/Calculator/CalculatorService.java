package com.scaler.productserviceapr21capstone.Calculator;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService
{
    public int add(int a, int b)
    {
        System.out.println("Service Logic: Before addition");
        int result = a+b;
        System.out.println("Service Logic: After addition");
        return result;
    }
}
