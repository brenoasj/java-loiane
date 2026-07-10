package com.breno.javaloiane.labsvariaveis;

import java.util.Scanner;

public class Ex4 {

    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.println("----------Média do bimestre-----------");

        System.out.println("Digite as notas do bimestre: ");

        System.out.print("Primeira nota: ");
        double a = sc.nextDouble();
        System.out.print("Segunda nota: ");
        double b = sc.nextDouble();
        System.out.print("Terceira nota: ");
        double c = sc.nextDouble();
        System.out.print("Quarta nota: ");
        double d = sc.nextDouble();

        double media = (a + b + c + d) / 4;

        System.out.printf("Sua média do bimestre é %.1f", media);

        sc.close();

    }

}
