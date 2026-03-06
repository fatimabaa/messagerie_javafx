package sn.isi.com.exam_semester1.entity;

import java.time.LocalDateTime;
import java.util.Date;

public class Message {
    private int id;
    private  User sender;
    private User receiver;
    private String contenu;
    private LocalDateTime dateEnvoi;
    private StatutMessage status;
}
