package com.breno.javaloiane.labsvariaveis;

import java.util.Scanner;

public class Ex3 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um numero: ");
        int x = sc.nextInt();
        System.out.println("Digite outro numero: ");
        int y = sc.nextInt();

        int soma = x + y;

        System.out.printf("A soma de %d e %d é = %d\n", x, y, soma);

        sc.close();
    }
}
