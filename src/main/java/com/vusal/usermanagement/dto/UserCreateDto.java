package com.vusal.usermanagement.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserCreateDto {
    @Column(unique = true)
    @Size(min =3 , max = 20)
    String username;
    @Size(min = 6)
    String password;
    @Column(unique = true)
    String email;
}
