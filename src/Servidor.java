void main() {
    ServerSocket servidor;
    int PUERTO = 5000;
    boolean activo = true;

    try {
        servidor = new ServerSocket(PUERTO);
        System.out.println("Servidor iniciado");

        while (activo) {

            Socket sc = servidor.accept();
            System.out.println("Cliente conectado");

            DataInputStream in = new DataInputStream(sc.getInputStream());
            DataOutputStream out = new DataOutputStream(sc.getOutputStream());

            while (true) {

                String mensaje = in.readUTF();
                System.out.println("Cliente: " + mensaje);

                if (mensaje.equalsIgnoreCase("EXIT")) {
                    System.out.println("Cerrando servidor...");
                    activo = false;
                    sc.close();
                    break;
                }

                // ✅ LLAMADA CORRECTA
                String respuesta = Analizador.procesar(mensaje);

                System.out.println("Servidor responde: " + respuesta);

                out.writeUTF(respuesta);
                out.flush();
            }
        }

        servidor.close();
        System.out.println("Servidor apagado");

    } catch (IOException e) {
        e.printStackTrace();
    }
}

public class Analizador {

    public static String procesar(String palabra) {
        if (palabra != null && !palabra.isEmpty()) {
            int letras = palabra.length();
            int vocales = 0;
            palabra = palabra.toLowerCase();

            for(int i = 0; i < palabra.length(); ++i) {
                char c = palabra.charAt(i);
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    ++vocales;
                }
            }

            return "Letras: " + letras + " | Vocales: " + vocales;
        } else {
            return "Error: palabra vacía";
        }
    }
}
