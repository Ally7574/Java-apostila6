package br.com.fiap.empressa.model;

public class Profissao {

    private String nome;


    public String exibirProfissao() {
        return "profissão: " + nome;
    }

    public Profissao(String nome){
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
