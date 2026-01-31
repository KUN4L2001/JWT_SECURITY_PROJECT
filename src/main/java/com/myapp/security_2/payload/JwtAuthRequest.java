package com.myapp.security_2.payload;

import lombok.Data;

@Data
public class JwtAuthRequest {
    private String username;
    private String password;


}
