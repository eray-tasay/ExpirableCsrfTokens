package com.eraytasay.db.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Table(name = "expirable_tokens")
@Entity
public class ExpirableToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "expirable_token_id")
    public int id;

    @Column(name = "creation_timestamp")
    public LocalDateTime creationDateTime = LocalDateTime.now();

    @Column(nullable = false)
    public String token;
}
