package br.com.poli.exercicio06;

import java.util.Scanner;

public class Main {
public static void main(String[] args) {
    
    float p1, p2, y1, y2;

  Scanner entrada = new Scanner(System.in);

    System.out.println("Entre com o primeiro ponto : ");
  p1 = entrada.nextFloat();
    System.out.println("Entre com o sugundo ponto : ");
  p2 = entrada.nextFloat();
    System.out.println("Entre com o terceiro ponto : ");
  y1 = entrada.nextFloat();
    System.out.println("Entre com o quarto ponto : ");
  y2 = entrada.nextFloat();

    System.out.println(Math.sqrt(Math.pow(p1-p2, 2) ) + (Math.pow(y1-y2, 2)));

}
}