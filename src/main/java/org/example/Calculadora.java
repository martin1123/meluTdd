package org.example;

public class Calculadora {

    public int sumar(int a, int b) {
        return a + b;
    }

    public int dividir(int a, int b) {
        if(b == 0) {
            throw new DivisionPor0Exception("No se puede divir por 0");
        }
        return a / b;
    }

    public int operar(Operacion operacion, int a, int b) {
        int result = 0;
        switch (operacion) {
            case RESTA -> result = a - b;
            case SUMA -> result = sumar(a, b);
            case MULTIPLICACION -> result = a * b;
            case DIVISION -> result = dividir(a, b);
        }
        return result;
    }
}
