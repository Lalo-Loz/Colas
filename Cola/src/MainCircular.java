public class MainCircular {
        public static void main(String[] args) {
            System.out.println("=== PRUEBA DE COLA DINÁMICA ===");
            ColaDinamica filaDinamica = new ColaDinamica();

            System.out.println("--- Agregando elementos de forma dinámica ---");
            filaDinamica.encolar(5);
            filaDinamica.encolar(15);
            filaDinamica.encolar(25);
            filaDinamica.encolar(35); // Crece sin restricciones de un array
            filaDinamica.mostrar();

            // Métodos de análisis requeridos por la práctica
            System.out.println("\n--- Ejecutando métodos de análisis ---");
            System.out.println("Total de nodos activos (contarElementos): " + filaDinamica.contarElementos());
            System.out.println("Elemento al frente sin desvincular (peek): " + filaDinamica.peek());

            System.out.println("\n--- Removiendo el frente ---");
            System.out.println("Desencolando: " + filaDinamica.desencolar());
            filaDinamica.mostrar();
            System.out.println("Nuevo conteo de elementos: " + filaDinamica.contarElementos());
        }
}

