package br.edu.pucgoias.cmp1552_aula12.repository;

public interface ContatoCallback<T> {

    void onSucesso(T resultado);

    void onErro(String mensagem);
}
