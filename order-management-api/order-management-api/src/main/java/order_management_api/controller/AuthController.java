package order_management_api.controller;
import org.springframework.security.authentication.AuthenticationManager;
import order_management_api.service.JwtService;
import order_management_api.dto.LoginRequest;
import order_management_api.dto.LoginResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
public class AuthController {
    
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }
    public LoginRequest login(LoginRequest req){
        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword());
        authenticationManager.authenticate(authToken);
        
        String token = jwtService.generateToken(authToken.getPrincipal());
    }

}
