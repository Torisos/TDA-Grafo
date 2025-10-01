public class EjemploGrafo {
    public static void main(String[] args) {
        Grafo g = new Grafo(5);

        g.agregarArista(0, 1);
        g.agregarArista(0, 4);
        g.agregarArista(1, 2);
        g.agregarArista(1, 3);
        g.agregarArista(1, 4);
        g.agregarArista(2, 3);
        g.agregarArista(3, 4);

        System.out.println("Representación del grafo:");
        g.mostrarGrafo();

        System.out.println("\nRecorrido BFS desde el nodo 0:");
        g.BFS(0);
    }
}
