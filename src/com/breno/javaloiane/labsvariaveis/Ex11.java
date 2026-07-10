package com.breno.javaloiane.labsvariaveis;

import java.util.Scanner;

public class Ex11 {

    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite 2 números inteiros e um real.");

        System.out.print("Digite o primeiro inteiro: ");
        int numero1 = sc.nextInt();
        System.out.print("Digite o segundo inteiro: ");
        int numero2 = sc.nextInt();
        System.out.print("Digite o numero real: ");
        double numero3 = sc.nextDouble();

        int a = (numero1 * 2) * (numero2 / 2);
        double b = (numero1 * 3) + numero3;
        double c = Math.pow(numero3, 3);

        System.out.printf("a) %d\n", a );
        System.out.printf("b) %f\n", b);
        System.out.printf("c) %f", c);

        sc.close();
    }
}
