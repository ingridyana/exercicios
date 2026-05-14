package br.com.poli.atividade04;

import java.util.Scanner; 
public class Main {
public static void main(String[] args) {
   Scanner entrada = new Scanner(System.in);
    int numero, valor;
    System.out.println("Digite um numero:");
    numero = entrada.nextInt();
    valor = numero%2;
    if(numero % 2 == 0){
        System.out.println("O numero e par");
    }else{
        System.out.println("O numero e impar");
    }
} 
}

