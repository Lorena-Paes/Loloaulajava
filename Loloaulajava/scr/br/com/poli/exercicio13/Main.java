package br.com.poli.exercicio13;

import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int num;
        System.out.println("digite o numero desejado: ");
        num = entrada.nextInt();
        if (num % 2 ==0){
            System.out.println("o numero e par");
        } else{
            System.out.println("o numero e impar");
        }
    entrada.close();
}
}