package sn.isi.com.exam_semester1.server;

import sn.isi.com.exam_semester1.entity.*;
import sn.isi.com.exam_semester1.repository.UserRepository;
import java.io.*;
import java.net.Socket;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.logging.Logger;

public class ClientHandler implements Runnable {

    private static final Logger log = Logger.getLogger(ClientHandler.class.getName());
    private final Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private User userConnecte;
    private final UserRepository userRepository = new UserRepository();

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            // Initialiser les flux de communication
            in  = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            String ligne;
            while ((ligne = in.readLine()) != null) {
                traiter(ligne);
            }

        } catch (IOException e) {
            log.warning("Connexion perdue : " + e.getMessage());
        } finally {
            deconnecter();
        }
    }

    private void traiter(String ligne) {

        String[] parts = ligne.split(":");
        String action = parts[0];

        switch (action) {
            case "INSCRIPTION" -> inscrire(parts);
            case "CONNEXION"   -> connecter(parts);
            case "MESSAGE"     -> envoyerMessage(parts);
            case "LOGOUT"      -> deconnecter();
            default -> out.println("ERREUR:Action inconnue");
        }
    }

    private String hacherMotDePasse(String mdp) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(mdp.getBytes());
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    private void inscrire(String[] parts) {
        String username = parts[1];
        String password = parts[2];
        String role     = parts.length > 3 ? parts[3] : "MEMBRE";

        if (userRepository.trouverParUsername(username).isPresent()) {
            out.println("INSCRIPTION_ERREUR:Username déjà utilisé");
            return;
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(hacherMotDePasse(password)); // RG9
        user.setRole(Role.valueOf(role));
        user.setStatus(Status.OFFLINE);
        user.setDateCreation(LocalDateTime.now());

        User saved = userRepository.sauvegarder(user);
        if (saved != null) {
            log.info("Inscription : " + username); // RG12
            out.println("INSCRIPTION_OK:" + username);
        } else {
            out.println("INSCRIPTION_ERREUR:Erreur serveur");
        }
    }

    private void connecter(String[] parts) {
        String username = parts[1];
        String password = parts[2];

        if (ChatServer.clientsConnectes.containsKey(username)) {
            out.println("CONNEXION_ERREUR:Déjà connecté ailleurs");
            return;
        }

        var optUser = userRepository.trouverParUsername(username);
        if (optUser.isEmpty()) {
            out.println("CONNEXION_ERREUR:Utilisateur introuvable");
            return;
        }

        User user = optUser.get();
        if (!user.getPassword().equals(hacherMotDePasse(password))) {
            out.println("CONNEXION_ERREUR:Mot de passe incorrect");
            return;
        }

        userConnecte = user;
        userConnecte.setStatus(Status.ONLINE);
        userRepository.mettreAJourStatut(user.getId(), Status.ONLINE);
        ChatServer.clientsConnectes.put(username, this);

        log.info("Connexion : " + username); // RG12
        out.println("CONNEXION_OK:" + username + ":" + user.getRole());
    }

    private void envoyerMessage(String[] parts) {
        if (userConnecte == null) {
            out.println("ERREUR:Non authentifié"); // RG2
            return;
        }

        String destinataireUsername = parts[1];
        String contenu = parts[2];

        if (contenu == null || contenu.isBlank()) {
            out.println("ERREUR:Message vide");
            return;
        }

        if (contenu.length() > 1000) {
            out.println("ERREUR:Message trop long");
            return;
        }

        var optDest = userRepository.trouverParUsername(destinataireUsername);
        if (optDest.isEmpty()) {
            out.println("ERREUR:Destinataire introuvable");
            return;
        }

        log.info("Message : " + userConnecte.getUsername() + " → " + destinataireUsername); // RG12

        ClientHandler destHandler = ChatServer.clientsConnectes.get(destinataireUsername);
        if (destHandler != null) {

            destHandler.envoyer("MESSAGE:" + userConnecte.getUsername() + ":" + contenu);
        }

    }

    public void deconnecter() {
        if (userConnecte != null) {
            // RG4 : mettre le statut OFFLINE
            userRepository.mettreAJourStatut(userConnecte.getId(), Status.OFFLINE);
            ChatServer.clientsConnectes.remove(userConnecte.getUsername());
            log.info("Déconnexion : " + userConnecte.getUsername()); // RG12
            userConnecte = null;
        }
        try { socket.close(); } catch (IOException ignored) {}
    }

    public void envoyer(String message) {
        out.println(message);
    }
}