package com.vusal.usermanagement.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;


@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
public class UserLoginDto {
    String username;
    String password;


}
