package br.com.poli.exercicio19;

import java.util.Scanner;

public class Main {
 public static void main(String[] args) {
    double ma, me, n1, n2, n3;
    Scanner entrada = new Scanner(System.in);
    System.out.println("Entre com o valor da nota 1");
    n1 = entrada.nextDouble();
    System.out.println("Entre com o valor da nota 2");
    n2 = entrada.nextDouble();
    System.out.println("Entre com o valor da nota 3");
    n3 = entrada.nextDouble();
    System.out.println("Entre com o valor de média de exercícios");
    me = entrada.nextDouble();
    ma = n1+(n2*2)*(n3*3)+me/7;
    if(ma>=9.0){
        System.out.println("A");
    }else{
        if(ma>=7.5 && ma <9.0){
             System.out.println("B");
        }else{
             if(ma>6.0 && ma <7.5){
                System.out.println("C e Aprovado");
            }else{
              if(ma>=4.0 && ma <6.0){
                System.out.println("D");
            }else{
                if(ma<4.0){
                    System.out.println("E e Reprovado");
                }
              }
            }
        }
    }

        
    }
}
