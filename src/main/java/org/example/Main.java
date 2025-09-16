package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");
        Calculadora calculadora = new Calculadora();
        int resultadoSuma =  calculadora.sumar(2,5);

        int resultadoSuma0 =  calculadora.sumar(0,0);
        System.out.println("El resultado de 2 + 5 = " + resultadoSuma);
        System.out.println("El resultado de 0 + 0 = " + resultadoSuma0);
    }
}