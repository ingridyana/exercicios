package br.com.poli.atividade02;
import java.util.Scanner;

public class Main {
public static void main(String[] args) {
    int idade;
      Scanner entrada =new Scanner(System.in);
     idade = entrada.nextInt();

     if(idade>18){
        System.out.println("Maior de idade");
     }else{
        System.out.println("Menor de idade");
     }

}
}
