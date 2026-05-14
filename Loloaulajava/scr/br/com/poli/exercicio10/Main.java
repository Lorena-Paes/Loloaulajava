package br.com.poli.exercicio10;
import java.util.Scanner;

public class Main {
    
public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
    int numeroaleatorio,sucessor;
   
System.out.println("Digite o numero desejado");
numeroaleatorio = entrada.nextInt();
sucessor=numeroaleatorio+1;
System.out.println("O sucessor do numero é:"+sucessor );


}


}