package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        Documento doc = new Documento();
        HistoricoDocumento historico = new HistoricoDocumento();

        doc.escrever("Versão 1 do documento");
        historico.adicionarEstado(doc.salvarEstado());

        doc.escrever("Versão 2 do documento");
        historico.adicionarEstado(doc.salvarEstado());

        doc.escrever("Versão 3 do documento");
        historico.adicionarEstado(doc.salvarEstado());

        System.out.println("Conteúdo atual: " + doc.getConteudo());

        doc.restaurarEstado(historico.obterEstado(0));
        System.out.println("Conteúdo restaurado: " + doc.getConteudo());
    }
}