package org.example;

public class Documento {

    private String conteudo;

    public void escrever(String novoConteudo) {
        this.conteudo = novoConteudo;
    }

    public String getConteudo() {
        return conteudo;
    }

    public DocumentoEstado salvarEstado() {
        return new DocumentoEstado(conteudo);
    }

    public void restaurarEstado(DocumentoEstado estado) {
        this.conteudo = estado.getConteudo();
    }
}