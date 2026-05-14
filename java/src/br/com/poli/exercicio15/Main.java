package br.com.poli.exercicio15;

import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    
    Scanner entrada = new Scanner(System.in);
    Double temperatura,celsius;
  System.out.println("Digite a temperatura:");
  temperatura = entrada.nextDouble();
  celsius=(temperatura-32)*(5/9);
  System.out.println("O valor da temperatura final é :"+celsius);

  }

}   
