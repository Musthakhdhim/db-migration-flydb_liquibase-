package com.migration.flydb.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users_registration")
public class user {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String job;
}
