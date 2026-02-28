package com.vusal.usermanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;


@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
@Table(name ="users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(unique = true)
    @Size(min =3 , max = 20)
    String username;
    @Column(unique = true)
    String email;
    @Size(min = 6)
    String password;
    Boolean active=true;
    Boolean locked=false;
    Integer loginAttempts=0;
    @CreationTimestamp
    LocalDateTime created_at;
}
