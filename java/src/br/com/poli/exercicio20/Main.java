package br.com.poli.exercicio20;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        int a, b, soma, subtracao, multiplicacao;

        Scanner entrada = new Scanner(System.in);
        System.out.println("Entre com o primeiro numero :");
        a = entrada.nextInt();
        System.out.println("Entre com o segundo numero :");
        b = entrada.nextInt();
        soma = a+b;
        System.out.println("Resultado da soma:" +soma);

        subtracao = a-b;
        System.out.println("Resultado da subtração:" +subtracao);
        multiplicacao = a*b;
        System.out.println("Resultado da multiplicação:" +multiplicacao);

    }
}
