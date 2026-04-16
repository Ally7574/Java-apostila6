package br.com.fiap.lanhouse.view;
import br.com.fiap.lanhouse.model.Computador;

public class Terminal {
    public static void main(String[] args) {

        Computador pc = new Computador("Intel i7", 1,
                "RTX 3060", 12, true, 32);

        Computador pichau = new Computador("I9", 2);
    }
}
