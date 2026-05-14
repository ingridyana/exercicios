package br.com.poli.exercicio05;

import java.util.Scanner;

public class Main {
public static void main(String[] args) {
    int numero;
    Scanner  entrada = new Scanner(System.in);

  
    System.out.println("Entre com um numero : ");
    numero = entrada.nextInt();
    
    if(numero > 20){
      System.out.println("numero maior que 20");
    }else         {
       System.out.println("numero menor que 20");
    }
    if(numero == 20){
      System.out.println("numero igual a 20");
    }else {
      System.out.println("numero menor que 20");
    }
}

}