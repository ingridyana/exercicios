package br.com.poli.exercicio11;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String nome="";
        double n_horas_trabalho,desc_inss,salario_bruto,salario_liq,desc_ir;
        int n_depen = 0;
        
        System.out.println("Entre com seu nome: ");
        nome = entrada.next();
        System.out.println("Entre com nº de horas trabalhadas: ");
        n_horas_trabalho = entrada.nextDouble();
        System.out.println("Entre com nº de dependentes: ");
        n_depen = entrada.nextInt();
        salario_bruto = n_horas_trabalho*45.0;
        salario_bruto += n_depen*150.0;
        desc_inss = salario_bruto*0.11;
        desc_ir = salario_bruto*0.07;
        salario_liq = salario_bruto - desc_inss - desc_ir;
        System.out.println("Funcionário: "+nome);
        System.out.println("Salario Bruto: R$ "+salario_bruto);
        System.out.println("Desc INSS: R$ "+desc_inss);
        System.out.println("Desc IR: R$ "+desc_ir);
        System.out.println("Salário Liquido: R$ "+salario_liq);
        
    }
}

