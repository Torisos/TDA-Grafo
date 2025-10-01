import java.util.*;

class Grafo {
    private int V; // número de vértices
    private LinkedList<Integer>[] adj; // listas de adyacencia

    // Constructor
    Grafo(int v) {
        V = v;
        adj = new LinkedList[v];
        for (int i = 0; i < v; ++i) {
            adj[i] = new LinkedList<>();
        }
    }

    // Agregar arista
    void agregarArista(int v, int w) {
        adj[v].add(w);  // v -> w
        adj[w].add(v);  // si es no dirigido
    }

    // Mostrar el grafo
    void mostrarGrafo() {
        for (int i = 0; i < V; i++) {
            System.out.print("Nodo " + i + " conectado con: ");
            for (Integer vecino : adj[i]) {
                System.out.print(vecino + " ");
            }
            System.out.println();
        }
    }

    // Recorrido BFS desde un nodo
    void BFS(int s) {
        boolean visitado[] = new boolean[V];
        Queue<Integer> cola = new LinkedList<>();

        visitado[s] = true;
        cola.add(s);

        while (!cola.isEmpty()) {
            int nodo = cola.poll();
            System.out.print(nodo + " ");

            for (int vecino : adj[nodo]) {
                if (!visitado[vecino]) {
                    visitado[vecino] = true;
                    cola.add(vecino);
                }
            }
        }
    }
}
