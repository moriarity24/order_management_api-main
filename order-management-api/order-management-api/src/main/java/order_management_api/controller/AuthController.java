package order_management_api.controller;
import org.springframework.security.authentication.AuthenticationManager;

import order_management_api.service.JwtService;


public class AuthController {
    
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }


}
