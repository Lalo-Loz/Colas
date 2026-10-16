public class MainEstatica {
        public static void main(String[] args) {
            System.out.println("=== PRUEBA DE COLA ESTÁTICA LINEAL ===");
            ColaEstatica fila = new ColaEstatica(3); // Capacidad máxima de 3

            // 1. Intentar ver el frente en una cola vacía
            System.out.println("Elemento al frente (peek): " + fila.peek());

            // 2. Encolar elementos
            System.out.println("\n--- Encolando 10, 20, 30 ---");
            fila.encolar(10);
            fila.encolar(20);
            fila.encolar(30);

            // 3. Probar Peek con datos
            System.out.println("Elemento al frente (peek): " + fila.peek());

            // 4. Intentar desbordar la cola
            System.out.println("\n--- Intentando encolar un cuarto elemento ---");
            fila.encolar(40);

            // 5. Desencolar
            System.out.println("\nDesencolando: " + fila.desencolar());
            System.out.println("Nuevo elemento al frente (peek): " + fila.peek());
        }

}
