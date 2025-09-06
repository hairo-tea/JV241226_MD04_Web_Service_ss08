package ra.session08.security.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.sql.Date;

@Component
public class JWTProvider {
    String  secret = "mainadmin";
    long expirationTime = 24*60*60*1000;

    //generateToken(String username): Tạo JWT token cho người dùng.
    public String generateToken(String username) {
        Date expirationDate = new Date(System.currentTimeMillis() + expirationTime);
        return Jwts.builder()
                .setSubject(username)
                .setExpiration(expirationDate)
                .signWith(SignatureAlgorithm.HS512, secret)
                .compact();
    }
    //validateToken(String token): Kiểm tra xem token có hợp lệ không.
    public boolean validateToken(String token) {
        return Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody() != null;
    }
    //getUsernameFromToken(String token): Lấy username từ token để xác thực.
    public String getUsernameFromToken(String token) {
        return Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody().getSubject();
    }
}
