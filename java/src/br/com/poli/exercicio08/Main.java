package br.com.poli.exercicio08;

import java.util.Scanner;

public class Main {
     public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
    Double volume,raio,altura,area;
    System.out.println("Digite o valor raio :");
    raio = entrada.nextDouble();
    System.out.println("Digite o valor da altura :");
    altura = entrada.nextDouble();
    area =(3.14*(raio*raio));
    volume =(area*altura);
    System.out.println("O valor do volume e"+volume);
    }
    
}



