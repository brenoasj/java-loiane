package com.breno.javaloiane.labsvariaveis;

import java.util.Scanner;

public class Ex5 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.println("---------Conversor de m para cm----------");

        System.out.println("Digite o número em metros: ");
        double m = sc.nextDouble();

        double c = m * 100;

        System.out.printf("O valor em cm é de %.2fcm", c);

    }
}
