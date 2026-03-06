package sn.isi.com.exam_semester1.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Date;
@Table
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(unique = true)
    private String username;
    private String password;
    private Role role;
    private Status status;
    private LocalDateTime dateCreation;
}
