package br.com.petit.events.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "tbl_sessions")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Session {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "session_id")
    private Integer id;
    @Column(name = "session_title", nullable = false, length = 255)
    private String title;
    @Column(name = "session_description", nullable = false)
    private LocalDate startDate;
    @Column(name = "session_start_time", nullable = false)
    private LocalTime startTime;
    @ManyToOne
    @JoinColumn(name = "tbl_conference_id_conference")
    private Conference conference;
    @ManyToMany
    @JoinTable(
        name = "tbl_subscriptions",
        joinColumns = @JoinColumn(name = "session_id"),
        inverseJoinColumns = @JoinColumn(name = "subscribed_user_id")
    )
    private List<User> users;
}
