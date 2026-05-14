package br.com.poli.exercicio04;

import java.util.Scanner;

public class Main {
public static void main(String[] args){
float salario, prestacao;

Scanner entrada = new Scanner(System.in);

System.out.println("Digite o valor do salario : ");
 salario = entrada.nextFloat();
 System.out.println("Digite o valor da prestacao : ");
 prestacao = entrada.nextFloat();
 
 if(prestacao > (salario*0.2)){
    System.out.println("Emprestimo não concedido!");
 }else{
    System.out.println("Emprestimo concedido!");
 }
}
}