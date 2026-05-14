package br.com.poli.exercicio07;

import java.util.Scanner;

public class Main {
 public static void main(String[] args) {
    float ms,km;
   Scanner entrada =  new Scanner(System.in);
   System.out.println("Digite o valor em ms : ");
   ms = entrada.nextFloat();
   km = ms*3.6f;
   System.out.println("O valor em km e : "+km);
 }
}
