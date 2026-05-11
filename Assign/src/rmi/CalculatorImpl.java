package rmi;

import CalcApp.CalculatorPOA;

public class CalculatorImpl extends CalculatorPOA {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public float divide(float a, float b) {

        if (b == 0)
            return 0;

        return a / b;
    }
}