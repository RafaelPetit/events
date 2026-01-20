package br.com.petit.events.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.service.annotation.GetExchange;

@Entity
@Table(name = "tbl_conferences")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Conference {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "conference_id")
    private Integer id;
    @Column(name = "user_name", nullable = false, length = 255)
    private String name;
    @Column(name = "conference_address", nullable = false, length = 500)
    private String address;
}
