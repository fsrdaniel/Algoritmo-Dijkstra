import Entidades.Dijkstra;
import Entidades.Grafo;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Grafo<String> grafo = new Grafo<>();
        List<String> pontos = new ArrayList<>();

        pontos.add("A");
        pontos.add("B");
        pontos.add("C");
        pontos.add("D");
        pontos.add("E");
        pontos.add("F");
        pontos.add("G");
        pontos.add("H");
        pontos.add("I");
        pontos.add("J");
        pontos.add("K");
        pontos.add("L");
        pontos.add("M");
        pontos.add("N");
        pontos.add("O");
        pontos.add("P");
        pontos.add("Q");
        pontos.add("R");
        pontos.add("S");
        pontos.add("T");
        pontos.add("U");
        pontos.add("V");
        pontos.add("X");

        for (String ponto : pontos) {

            grafo.adicionarVertice(ponto);
        }

        grafo.adicinarAresta(300, "A", "B");
        grafo.adicinarAresta(300, "B", "A");
        grafo.adicinarAresta(47, "B", "C");
        grafo.adicinarAresta(47, "C", "B");
        grafo.adicinarAresta(62, "C", "D");
        grafo.adicinarAresta(62, "D", "C");
        grafo.adicinarAresta(8, "D", "E");
        grafo.adicinarAresta(8, "E", "D");
        grafo.adicinarAresta(13, "D", "F");
        grafo.adicinarAresta(13, "F", "D");
        grafo.adicinarAresta(141, "C", "H");
        grafo.adicinarAresta(141, "H", "C");
        grafo.adicinarAresta(138, "H", "I");
        grafo.adicinarAresta(138, "I", "H");
        grafo.adicinarAresta(153, "I", "J");
        grafo.adicinarAresta(153, "J", "I");
        grafo.adicinarAresta(512, "J", "K");
        grafo.adicinarAresta(512, "K", "J");
        grafo.adicinarAresta(135, "K", "L");
        grafo.adicinarAresta(135, "L", "K");
        grafo.adicinarAresta(50, "L", "M");
        grafo.adicinarAresta(50, "M", "L");
        grafo.adicinarAresta(187, "L", "N");
        grafo.adicinarAresta(187, "N", "L");
        grafo.adicinarAresta(108, "N", "O");
        grafo.adicinarAresta(108, "O", "N");
        grafo.adicinarAresta(82, "O", "P");
        grafo.adicinarAresta(82, "P", "O");
        grafo.adicinarAresta(215, "P", "Q");
        grafo.adicinarAresta(215, "Q", "P");
        grafo.adicinarAresta(97, "Q", "R");
        grafo.adicinarAresta(97, "R", "Q");
        grafo.adicinarAresta(33, "R", "S");
        grafo.adicinarAresta(33, "S", "R");
        grafo.adicinarAresta(38, "S", "V");
        grafo.adicinarAresta(38, "V", "S");
        grafo.adicinarAresta(370, "V", "A");
        grafo.adicinarAresta(370, "A", "V");
        grafo.adicinarAresta(317, "A", "X");
        grafo.adicinarAresta(317, "X", "A");
        grafo.adicinarAresta(107, "X", "U");
        grafo.adicinarAresta(107, "U", "X");
        grafo.adicinarAresta(210, "U", "V");
        grafo.adicinarAresta(210, "V", "U");
        grafo.adicinarAresta(22, "T", "U");
        grafo.adicinarAresta(22, "U", "T");
        grafo.adicinarAresta(207, "S", "T");
        grafo.adicinarAresta(207, "T", "S");
        grafo.adicinarAresta(243, "R", "T");
        grafo.adicinarAresta(243, "T", "R");

        System.out.print("Digite o ponto de partida: ");
        String inicio = scanner.nextLine().toUpperCase();
        System.out.print("Digite o ponto de chegada: ");
        String fim = scanner.nextLine().toUpperCase();

        Dijkstra<String> dijkstra = new Dijkstra<>();

        dijkstra.menorCaminho(grafo, inicio, fim);
    }
}