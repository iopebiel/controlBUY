package com.iope.controlbuy.model.entity;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name="app_user")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String username;
    @Column(name="password_hash", nullable = false)
    private String password;
    @Column(nullable = false)
    private String email;
}
