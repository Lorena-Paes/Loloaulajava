package br.com.poli.exercicio03;
import java.util.Scanner;

/*
Receber um valor qualquer do teclado e imprimir esse valor com reajuste de 10%;
*/

public class Main {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
Double valor1, valor2;
System.out.println("Digite o valor desejado: ");
valor1 = entrada.nextDouble();
valor2 = (valor1*0.1)+valor1;
System.out.println("o valor com o acrescimo e: "+valor2);
entrada.close();

}



}