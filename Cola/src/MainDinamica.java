public class MainDinamica {
    public static void main(String[] args) {
        ColaDinamica fila = new ColaDinamica();

        System.out.println("--- Probando Cola Dinámica ---");
        fila.encolar(10);
        fila.encolar(20);
        fila.encolar(30);

        fila.mostrar();
        System.out.println("Elementos totales: " + fila.contarElementos());
        System.out.println("Elemento al frente (peek): " + fila.peek());

        System.out.println("Desencolando: " + fila.desencolar());
        fila.mostrar();
    }
}
