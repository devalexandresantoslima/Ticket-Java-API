package com.devalexandrelima.ticket_api.Entitys;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    Long id;

    @Column(name = "user_id", nullable = false) Integer user_id;

    @Column(name = "name", nullable = false) String name;

    @Column(name = "event_id", nullable = false) Integer event_id;

    @Column(name = "orden_id", nullable = false) Long orden_id;

    @Column(name = "number", nullable = false) Long number;

    @Column(name = "code", nullable = false) Long code;

    @Column(name = "assent", nullable = false) Long accent;

    @Column(name = "desc", nullable = false) String desc;
}
