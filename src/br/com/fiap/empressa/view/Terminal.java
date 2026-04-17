package br.com.fiap.empressa.view;

import java.util.Scanner;

import br.com.fiap.empressa.model.Funcionario;
import br.com.fiap.empressa.model.Profissao;

public class Terminal {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);
        System.out.println("digite o nome do funcionario: ");
        String nome = leitor.next() + leitor.nextLine();
        System.out.println("digite a matricula do funcionario");
        long matricula = leitor.nextLong();
        System.out.println("digite a profissão do funcionario: ");
        String pro = leitor.next() + leitor.nextLine();
        System.out.println("digite o salario do funcionario: ");
        double salario = leitor.nextDouble();

        System.out.println("nome: " + nome + " | matricula: " + matricula + " | salario: " + salario);
        System.out.println("profissão: " + pro);
    }
}
