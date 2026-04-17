package br.com.fiap.empressa.model;

public class Profissao {

    private String pro;


    public String exibirProfissao() {
        return "profissão: " + pro;
    }

    public Profissao(String nome){
        this.pro = pro;
    }

    public String getNome() {
        return pro;
    }

    public void setNome(String nome) {
        this.pro = pro;
    }
}
