package sn.isi.com.exam_semester1.server;

import sn.isi.com.exam_semester1.repository.UserRepository;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.logging.Logger;

public class ChatServer {


    public static final int PORT = 12345;

    public static final Logger log = Logger.getLogger(ChatServer.class.getName());

    public static final ConcurrentHashMap<String, ClientHandler> clientsConnectes
            = new ConcurrentHashMap<>();

    private static final ExecutorService pool = Executors.newCachedThreadPool();

    public static void main(String[] args) {
        log.info("Serveur démarré sur le port " + PORT);

        new UserRepository();
        log.info("Base de données initialisée !");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            while (true) {

                Socket socket = serverSocket.accept();
                log.info("Nouveau client connecté : " + socket.getInetAddress());

                ClientHandler handler = new ClientHandler(socket);
                pool.execute(handler);
            }

        } catch (IOException e) {
            log.severe("Erreur serveur : " + e.getMessage());
        }
    }
}