package br.com.poli.exercicio03;
import java.util.Scanner;
public class Main {
public static void main(String[] args) {
    double valordoteclado, reajuste;
    Scanner entrada = new Scanner(System.in);

    System.out.println("entre com um valor do teclado : ");
valordoteclado = entrada.nextDouble();

reajuste = valordoteclado+(valordoteclado*0.10);
System.out.println("seu reajuste e: "+reajuste);
}
}
