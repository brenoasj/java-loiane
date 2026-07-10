package com.breno.javaloiane.labsvariaveis;

import java.util.Scanner;

public class Ex9 {

    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.println("---Farenheit --> Celsius---");

        System.out.print("Temperatura em Fahrenheit: ");
        double fahrenheit = sc.nextDouble();

        double celsius = (5 * (fahrenheit - 32)) / 9;

        System.out.printf("A temperatura equivale %.1f°\n em celcius", celsius);

        sc.close();
    }
}
