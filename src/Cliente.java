void main() {
    String HOST = "localhost";
    int PUERTO = 5000;

    try {
        Socket socket = new Socket("localhost", 5000);
        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.print("Escribí una palabra (o EXIT): ");
            String mensaje = sc.nextLine();
            out.writeUTF(mensaje);
            out.flush();
            if (mensaje.equalsIgnoreCase("EXIT")) {
                System.out.println("Conexión cerrada");
                socket.close();
                break;
            }

            String respuesta = in.readUTF();
            System.out.println("Servidor: " + respuesta);
        }
    } catch (IOException e) {
        e.printStackTrace();
    }

}

