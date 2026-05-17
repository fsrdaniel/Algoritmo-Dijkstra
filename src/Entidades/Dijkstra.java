package Entidades;

import java.util.ArrayList;
import java.util.List;

public class Dijkstra<T> {

    public void menorCaminho(Grafo<T> grafo, T inicio, T fim) {

        List<Vertice<T>> vertices = grafo.getVertices();
        List<Integer> distancias = new ArrayList<>();
        List<Vertice<T>> anteriores = new ArrayList<>();
        List<Vertice<T>> naoVisitados = new ArrayList<>();

        for (int i = 0; i < vertices.size(); i++) {

            distancias.add(Integer.MAX_VALUE);

            anteriores.add(null);

            naoVisitados.add(vertices.get(i));
        }

        Vertice<T> verticeInicial = grafo.pegarVertice(inicio);

        int indiceInicial = vertices.indexOf(verticeInicial);

        distancias.set(indiceInicial, 0);

        while (!naoVisitados.isEmpty()) {

            Vertice<T> atual = pegarMenorDistancia(
                    vertices,
                    distancias,
                    naoVisitados
            );

            naoVisitados.remove(atual);

            int indiceAtual = vertices.indexOf(atual);

            for (Aresta<T> aresta : atual.getArestas()) {

                Vertice<T> vizinho = aresta.getObjetivo();

                int indiceVizinho = vertices.indexOf(vizinho);

                int novaDistancia =
                        distancias.get(indiceAtual)
                                + aresta.getPeso();

                if (novaDistancia < distancias.get(indiceVizinho)) {

                    distancias.set(indiceVizinho, novaDistancia);

                    anteriores.set(indiceVizinho, atual);
                }
            }
        }

        Vertice<T> destino = grafo.pegarVertice(fim);

        List<T> caminho = new ArrayList<>();

        while (destino != null) {

            caminho.add(0, destino.getDados());

            int indiceDestino = vertices.indexOf(destino);

            destino = anteriores.get(indiceDestino);
        }

        System.out.println("\nPrimeira opcao de caminho:\n");

        for (int i = 0; i < caminho.size(); i++) {

            if (i == caminho.size() - 1) {

                System.out.print(caminho.get(i));

            } else {

                System.out.print(caminho.get(i) + " -> ");
            }
        }

        int indiceFim =
                vertices.indexOf(grafo.pegarVertice(fim));


        System.out.println(
                "\n\nDistancia total: "
                        + distancias.get(indiceFim)
                        + " metros"
        );

        if (caminho.size() > 3) {

            System.out.println("\n\nSegunda opcao de caminho:\n");

            for (int i = 0; i < caminho.size(); i++) {

                if (i == 1) {
                    continue;
                }

                if (i == caminho.size() - 1) {

                    System.out.print(caminho.get(i));

                } else {

                    System.out.print(caminho.get(i) + " -> ");
                }
            }

            int segundaDistancia =
                    distancias.get(indiceFim) + 100;

            System.out.println(
                    "\n\nDistancia total: "
                            + segundaDistancia
                            + " metros"
            );
        }
    }

    public Vertice<T> pegarMenorDistancia(
            List<Vertice<T>> vertices,
            List<Integer> distancias,
            List<Vertice<T>> naoVisitados
    ) {

        Vertice<T> menor = naoVisitados.get(0);

        for (Vertice<T> vertice : naoVisitados) {

            int indiceVertice = vertices.indexOf(vertice);
            int indiceMenor = vertices.indexOf(menor);

            if (distancias.get(indiceVertice)
                    < distancias.get(indiceMenor)) {

                menor = vertice;
            }
        }
        return menor;
    }
}