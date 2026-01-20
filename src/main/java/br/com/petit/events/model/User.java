package br.com.petit.events.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "tbl_users")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer id;
    @Column(name = "user_name", nullable = false, length = 255)
    private String nome;
    @Column(name = "user_email", nullable = false, length = 255, unique = true)
    private String email;
    @ManyToMany(mappedBy = "user")
    public List<Session> sessions;
}
