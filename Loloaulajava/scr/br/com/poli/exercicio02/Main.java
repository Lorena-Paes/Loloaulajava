package br.com.poli.exercicio02;
import java.util.Scanner;
/*
Faça um algoritmo que leia as 3 notas de um aluno e calcule a média final deste aluno. Considerar
que a média é ponderada e que o peso das notas é: 2, 3 e 5, respectivamente.
*/
public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double nota1,nota2,nota3,media;

        System.out.println("Digite a 1ª nota: ");
        nota1 = entrada.nextDouble();
        System.out.println("Digite a 2ª nota: ");
        nota2 = entrada.nextDouble();
        System.out.println("Digite a 3ª nota: ");
        nota3 = entrada.nextDouble();

        media = (nota1*2+nota2*3+nota3*5)/10;
        System.out.println("Sua média foi: "+media);
    }
}