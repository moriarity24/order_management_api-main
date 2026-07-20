package order_management_api.service;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.function.Function;
import io.jsonwebtoken.Claims;

public class JwtService {
    public String generateToken(UserDetails userDetails){return "dummy-token";};
    public boolean validateToken(String token, UserDetails userDetails){return true;};
    public String extractUsername(String token){return "dummy-username";};
    public java.util.Date extractExpiration(String token){return null;}; 
    public String extractClaims(String token){return "dummy-claims";};   

    private<T> T extractClaim(
        String token,
        Function<Claims, T> claimsResolver){ return null;};
    
}
