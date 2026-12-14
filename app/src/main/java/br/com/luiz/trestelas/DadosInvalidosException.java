package br.com.luiz.trestelas;

/** Lançada quando falta alguma resposta antes de salvar. */
public class DadosInvalidosException extends Exception {
    public DadosInvalidosException(String mensagem) {
        super(mensagem);
    }
}
