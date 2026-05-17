package Entidades;

import java.util.ArrayList;
import java.util.List;

public class Vertice<T> {

    private T dados;
    private List<Aresta<T>> arestas;

    public Vertice(T dados) {
        this.dados = dados;
        this.arestas = new ArrayList<>();
    }

    public T getDados() {
        return dados;
    }

    public List<Aresta<T>> getArestas() {
        return arestas;
    }

    public void adicionarArestas(int peso, Vertice<T> objetivo) {
        arestas.add(new Aresta<>(peso, objetivo));
    }
}
