package com.br.response;

public class PsicologiaResponse<T> {

    private String mensagem;
    private T dados;

    public PsicologiaResponse(String mensagem, T dados) {
        this.mensagem = mensagem;
        this.dados = dados;
    }

    public String getMensagem() {
        return mensagem;
    }

    public T getDados() {
        return dados;
    }
}