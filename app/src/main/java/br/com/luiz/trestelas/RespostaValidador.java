package br.com.luiz.trestelas;

public final class RespostaValidador {
    private RespostaValidador() { }

    public static void validar(String nome, String cidade, String cor) throws DadosInvalidosException {
        if (vazio(nome)) throw new DadosInvalidosException("Digite seu nome antes de salvar");
        if (vazio(cidade)) throw new DadosInvalidosException("Escolha uma cidade antes de salvar");
        if (vazio(cor)) throw new DadosInvalidosException("Escolha uma cor antes de salvar");
    }

    private static boolean vazio(String valor) {
        return valor == null || valor.trim().isEmpty();
    }
}
