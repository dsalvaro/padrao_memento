package org.example;

import java.util.ArrayList;
import java.util.List;

public class HistoricoDocumento {

    private List<DocumentoEstado> historico = new ArrayList<>();

    public void adicionarEstado(DocumentoEstado estado) {
        historico.add(estado);
    }

    public DocumentoEstado obterEstado(int index) {
        return historico.get(index);
    }

    public int totalEstados() {
        return historico.size();
    }
}
