package Entidades;

public class Aresta<T>{

    private int peso;
    private Vertice<T> objetivo;

    public Aresta(int peso, Vertice<T> objetivo) {
        this.peso = peso;
        this.objetivo = objetivo;
    }

    public int getPeso() {
        return peso;
    }

    public Vertice<T> getObjetivo() {
        return objetivo;
    }
}
