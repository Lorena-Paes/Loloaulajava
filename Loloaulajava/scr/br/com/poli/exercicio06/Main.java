package br.com.poli.exercicio06;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    int xa,xb,ya,yb;
        double dab;
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o valor do ponto A(X,Y): ");
        xa = input.nextInt();
        ya = input.nextInt();
        System.out.println("Digite o valor do ponto B(X,Y): ");
        xb = input.nextInt();
        yb = input.nextInt();
        dab =  ((xb-xa)*(xb-xa)) +  ((yb-ya)*(yb-ya));
        dab = Math.sqrt(dab);
        System.out.println("A distancia entre os pontos A e B: "+dab);

    }
}
