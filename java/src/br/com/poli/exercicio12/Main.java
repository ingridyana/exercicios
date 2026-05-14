package br.com.poli.exercicio12;
import java.util.Scanner;

public class Main {
public static void main(String[] args) {
   
    Scanner entrada = new Scanner(System.in);
    double salario, desconto;
     System.out.println("Digite o valor do salario");
     salario = entrada.nextDouble();
     desconto = salario-(salario*0.11);
     System.out.println("Seu desconto e igual:"+desconto);
     if(desconto <= 334.29){
        System.out.println("Desconto aprovado");
     }else{
        System.out.println("Desconto negado");
     }


     

}
}
