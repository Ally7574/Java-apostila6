package br.com.fiap.empressa.view;

import br.com.fiap.empressa.model.Funcionario;
import br.com.fiap.empressa.model.Profissao;

public class Terminal {
    public static void main(String[] args) {

        Profissao pro = new Profissao("ADS");
        Funcionario a = new Funcionario(571046, "Allyson");

        System.out.println("informação: " + a);
        System.out.println("profissão: " + pro);
    }
}
