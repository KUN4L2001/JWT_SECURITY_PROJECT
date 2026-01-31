package com.myapp.security_2;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Base64;

public class Launch {
    public static void main(String[] args) {
        SecretKey secretKey = Jwts.SIG.HS512.key().build();
        String encodedToString = Base64.getEncoder().encodeToString(secretKey.getEncoded());
        System.out.println(encodedToString);
    }
}
