package main.java.com.example;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int dividir(int a, int b) throws ArithmeticException {
        if(b!=0){
            return a/b;
        }
        throw new ArithmeticException("No se puede dividir por 0");
    }
}

