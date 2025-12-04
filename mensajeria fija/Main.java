import java.util.*;

// ========== INTERFAZ ==========
interface CanalMensaje {
    void enviar(String mensaje);
}

// ========== CANALES ==========
class CanalWhatsApp implements CanalMensaje {
    public void enviar(String mensaje) {
        System.out.println("[WhatsApp] " + mensaje);
    }
}

class CanalEmail implements CanalMensaje {
    public void enviar(String mensaje) {
        System.out.println("[Email] " + mensaje);
    }
}

class CanalSMS implements CanalMensaje {
    public void enviar(String mensaje) {
        System.out.println("[SMS] " + mensaje);
    }
}

// ========== NOTIFICADOR ==========
class Notificador {
    private List<CanalMensaje> canales = new ArrayList<CanalMensaje>();

    // Los canales se agregan en un orden FIJO
    public Notificador() {
        canales.add(new CanalWhatsApp());
        canales.add(new CanalEmail());
        canales.add(new CanalSMS());
    }

    public void enviar(String mensaje) {
        for (CanalMensaje canal : canales) {
            canal.enviar(mensaje);
        }
    }
}

// ========== MAIN ==========
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Notificador notificador = new Notificador();

        System.out.println("=== SISTEMA DE MENSAJES ===");
        System.out.print("Escribe el mensaje a enviar: ");
        String mensaje = sc.nextLine();

        System.out.println("\n=== ENVIANDO EN ORDEN PREDEFINIDO ===");
        notificador.enviar(mensaje);
        System.out.println("====================================");

        sc.close();
    }
}