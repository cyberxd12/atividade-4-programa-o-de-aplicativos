package br.com.luiz.trestelas;

/** Respostas que o usuário dá nas três telas: nome, cidade e cor favorita. */
public class Resposta {
    private final String nome;
    private final String cidade;
    private final String cor;

    public Resposta(String nome, String cidade, String cor) {
        this.nome = nome;
        this.cidade = cidade;
        this.cor = cor;
    }

    public String getNome() { return nome; }

    public String getCidade() { return cidade; }

    public String getCor() { return cor; }
}
