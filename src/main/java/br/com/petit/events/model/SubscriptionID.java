package br.com.petit.events.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class SubscriptionID {
    @ManyToOne
    @JoinColumn(name = "subscribed_user_id")
    private User user;
    @ManyToOne
    @JoinColumn(name = "session_id")
    private Session session;

}
