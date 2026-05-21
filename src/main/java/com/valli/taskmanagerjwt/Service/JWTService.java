package com.valli.taskmanagerjwt.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Service
public class JWTService {
    private String SECRET="myverylongsecretkeymyverylongsecretkey12345";

    private SecretKey KEY= Keys.hmacShaKeyFor(
            SECRET.getBytes(StandardCharsets.UTF_8)
    );

    public String generateToken(String email)
    {


       return Jwts.builder().setSubject(email).setIssuedAt(new Date()).setExpiration(new Date( System.currentTimeMillis()
               + 1000 * 60 * 60)).signWith(KEY,
               SignatureAlgorithm.HS256
//               SECRET_KEY
       ).compact();
    }

    //============== extract email ================//

    public String extractEmail(String token)
    {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject();}

    //==================== validate token =============//

    public boolean validateToken(String token)
    {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(KEY)
                    .build()
                    .parseClaimsJws(token);
            return  true;
        } catch (Exception e) {
          return  false;
        }

    }
}
