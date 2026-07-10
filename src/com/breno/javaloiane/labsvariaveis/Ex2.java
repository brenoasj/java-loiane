package com.breno.javaloiane.labsvariaveis;

import java.util.Scanner;

public class Ex2 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        int x = sc.nextInt();
        System.out.println("O número digitado foi: " + x);

        sc.close();
    }
}
