package br.com.poli.exercicio04;
import java.util.Scanner;

public class Main {
    
public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
double salario,prestacao;
System.out.println("digite o valor do salario");
salario = entrada.nextDouble();
System.out.println("digite o valor da prestacao");
prestacao = entrada.nextDouble();
if(prestacao > salario*0.2){
System.out.println("nao sera concedido");

}else{
    
    System.out.println("sera concedido");
}

}

}

