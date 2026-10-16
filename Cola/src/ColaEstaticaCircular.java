public class ColaEstaticaCircular {
    private int[] cola;
    private int frente;
    private int fin;
    private int tamaño; // Controla cuántos elementos reales hay
    private int capacidad;

    public ColaEstaticaCircular(int capacidad) {
        this.capacidad = capacidad;
        this.cola = new int[capacidad];
        this.frente = 0;
        this.fin = -1;
        this.tamaño = 0;
    }

    public boolean estaVacia() {
        return tamaño == 0;
    }

    public boolean estaLlena() {
        return tamaño == capacidad;
    }

    public void encolar(int x) {
        if (estaLlena()) {
            System.out.println("La cola circular está llena");
            return;
        }
        fin = (fin + 1) % capacidad;
        cola[fin] = x;
        tamaño++;
    }

    public int desencolar() {
        if (estaVacia()) {
            System.out.println("La cola circular está vacía");
            return -1;
        }
        int valor = cola[frente];
        frente = (frente + 1) % capacidad;
        tamaño--;
        return valor;
    }

    public int peek() {

        if (tamaño == 0) {
            System.out.println("La cola circular está vacía.");
            return -1;
        }
        return cola[frente];
    }

    public void mostrar() {
        if (estaVacia()) {
            System.out.println("Cola vacía");
            return;
        }
        System.out.print("Frente -> ");
        int aux = frente;
        for (int i = 0; i < tamaño; i++) {
            System.out.print("[" + cola[aux] + "] ");
            aux = (aux + 1) % capacidad;
        }
        System.out.println("<- Fin");
    }
}

