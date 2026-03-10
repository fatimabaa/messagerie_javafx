package sn.isi.com.exam_semester1.client;

import java.io.*;
import java.net.Socket;

public class ClientSocket {

    private static final String HOTE = "localhost";
    private static final int PORT = 12345;

    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private boolean connecte = false;


    public boolean connecterServeur() {
        try {
            socket = new Socket(HOTE, PORT);
            out = new PrintWriter(socket.getOutputStream(), true);
            in  = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            connecte = true;
            return true;
        } catch (IOException e) {
            connecte = false;
            return false;
        }
    }


    public void envoyer(String message) {
        if (connecte) out.println(message);
    }

    public String lire() {
        try {
            return in.readLine();
        } catch (IOException e) {
            return null;
        }
    }


    public void fermer() {
        try {
            connecte = false;
            if (socket != null) socket.close();
        } catch (IOException ignored) {}
    }

    public boolean isConnecte() { return connecte; }
}