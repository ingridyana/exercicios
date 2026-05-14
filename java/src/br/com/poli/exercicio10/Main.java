package br.com.poli.exercicio10;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        int numero,sucessor;
        System.out.println("Digite um numero :");
        numero = entrada.nextInt();
        sucessor = numero+1;
        System.out.println("O sucessor desse numero é :"+sucessor);
    
}
}
