package com.devalexandrelima.ticket_api.Entitys;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Orden {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    Long id;

    @Column(name = "user_id", nullable = false) Integer user_id;

    @Column(name = "name", nullable = false) String name;

    @Column(name = "event_id", nullable = false) Integer event_id;

    @Column(name = "ticket_id", nullable = false) Long orden_id;

    @Column(name = "payment_status", nullable = false) String payment_status;

    @Column(name = "payment_method", nullable = false) String payment_method;

    @Column(name = "price", nullable = false) Double price;
}
