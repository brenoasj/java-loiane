package com.breno.javaloiane.labsvariaveis;

import java.util.Scanner;

public class Ex6 {

    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("----------Cálculo da área de um círculo----------");

        System.out.println("Digite o raio(cm): ");
        double raio = sc.nextDouble();

        double area = Math.PI * Math.pow(raio, 2);

        System.out.printf("A area do círculo é %.2fcm²", area);
    }
}
