import java.util.*;

// INTERFAZ: define el método común a todas las plataformas
interface CanalMensaje {
    void enviar(String mensaje);
}

// IMPLEMENTACIONES CONCRETAS
class CanalWhatsApp implements CanalMensaje {
    public void enviar(String mensaje) {
        System.out.println("Enviando por WhatsApp: " + mensaje);
    }
}

class CanalEmail implements CanalMensaje {
    public void enviar(String mensaje) {
        System.out.println("Enviando por Email: " + mensaje);
    }
}

class CanalSMS implements CanalMensaje {
    public void enviar(String mensaje) {
        System.out.println("Enviando por SMS: " + mensaje);
    }
}

// CLASE QUE USA LOS CANALES
class Notificador {
    private List<CanalMensaje> canales = new ArrayList<>();

    // Agrega canales en el orden que el usuario elija
    public void agregarCanal(CanalMensaje canal) {
        canales.add(canal);
    }

    // Envía el mensaje a todos los canales, en el orden elegido
    public void enviar(String mensaje) {
        for (CanalMensaje canal : canales) {
            canal.enviar(mensaje);
        }
    }

    // Muestra los canales disponibles (para el menú)
    public static void mostrarOpciones() {
        System.out.println("1. WhatsApp");
        System.out.println("2. Email");
        System.out.println("3. SMS");
        System.out.println("0. Enviar mensaje");
    }
}

// CLASE EJECUTORA
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Notificador notificador = new Notificador();
        boolean continuar = true;

        System.out.println("=== SISTEMA DE NOTIFICACIONES ===");
        System.out.println("Elegí el orden en que querés enviar los mensajes.");
        System.out.println("Cuando termines, presioná 0 para enviar.");

        while (continuar) {
            Notificador.mostrarOpciones();
            System.out.print("Seleccioná una opción: ");
            int opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    notificador.agregarCanal(new CanalWhatsApp());
                    System.out.println("Canal WhatsApp agregado.");
                    break;
                case 2:
                    notificador.agregarCanal(new CanalEmail());
                    System.out.println("Canal Email agregado.");
                    break;
                case 3:
                    notificador.agregarCanal(new CanalSMS());
                    System.out.println("Canal SMS agregado.");
                    break;
                case 0:
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }
        }

        sc.nextLine(); // limpiar buffer
        System.out.print("Escribí el mensaje a enviar: ");
        String mensaje = sc.nextLine();

        System.out.println("\n=== ENVIANDO MENSAJE ===");
        notificador.enviar(mensaje);
        System.out.println("=== ENVÍO FINALIZADO ===");
        sc.close();
    }
}