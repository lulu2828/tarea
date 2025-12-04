public class Semaforo {

    public static void main(String[] args) {

        while (true) {  // 🔁 Bucle infinito

            // Estado: ROJO
            System.out.println("🔴 Luz ROJA encendida");
            esperar(10); // Espera 10 segundos

            // Estado: VERDE
            System.out.println("🟢 Luz VERDE encendida");
            esperar(15); // Espera 15 segundos

            // Estado: AMARILLO
            System.out.println("🟡 Luz AMARILLA encendida");
            esperar(3); // Espera 3 segundos

            // Después vuelve automáticamente a ROJO (inicio del bucle)
        }
    }

    // Método auxiliar para pausar la ejecución por 'segundos'
    private static void esperar(int segundos) {
        try {
            Thread.sleep(segundos * 1000); // Convierte a milisegundos
        } catch (InterruptedException e) {
            System.err.println("Error en la pausa del semáforo: " + e.getMessage());
        }
    }
}