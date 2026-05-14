package br.com.poli.exercicio17;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int pa, a1, r, n, q;
        double pg =0.0;
       Scanner entrada = new Scanner(System.in);
       
       System.out.println("Entre com o primeiro termo da PA");
       a1 = entrada.nextInt();
       System.out.println("Entre com a razão da PA");
       r = entrada.nextInt();
       System.out.println("Entre com a posição da PA");
       n = entrada.nextInt();
       pa = a1+(n-1)*r;
       System.out.println("O valor da PA é : "+pa);
       
       System.out.println("Entre com o primeiro termo da PG");
       a1 = entrada.nextInt();
       System.out.println("Entre com a razão da PG");
       q = entrada.nextInt();
       System.out.println("Entre com a posição da PG");
       n = entrada.nextInt();
       pg = a1*Math.pow(q, (n-1));
       System.out.println("O valor da PG é : "+pg);
       
    }

}
