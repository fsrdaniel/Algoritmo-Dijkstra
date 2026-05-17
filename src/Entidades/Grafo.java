package Entidades;

import java.util.ArrayList;
import java.util.List;

public class Grafo<T>{

    private List<Vertice<T>> vertices;

    public Grafo() {
        this.vertices = new ArrayList<>();
    }

    public void adicionarVertice(T dados) {
        vertices.add(new Vertice<>(dados));
    }

    public Vertice<T> pegarVertice(T dados) {
        for (Vertice<T> vertice : vertices) {
            if (vertice.getDados().equals(dados)) {
                return vertice;
            }
        }
        return null;
    }

    public void adicinarAresta(int peso, T dadosInicio, T dadosFim) {
        Vertice<T> inicio = pegarVertice(dadosInicio);
        Vertice<T> fim = pegarVertice(dadosFim);

        inicio.adicionarArestas(peso, fim);
    }

    public List<Vertice<T>> getVertices() {
        return vertices;
    }
}
