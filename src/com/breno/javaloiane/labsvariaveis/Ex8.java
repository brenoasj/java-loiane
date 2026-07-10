package com.breno.javaloiane.labsvariaveis;

import java.util.Scanner;

public class Ex8 {

    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.println("----------Cálculo do salário----------");

        System.out.print("Quanto você ganha por hora? ");
        double valorPorHora = sc.nextDouble();
        System.out.print("Quantas horas trabalhadas no mês? ");
        int horas = sc.nextInt();

        double salario = valorPorHora * horas;

        System.out.printf("Seu salário esse mês é de R$%.2f\n", salario);

        sc.close();
    }
}
