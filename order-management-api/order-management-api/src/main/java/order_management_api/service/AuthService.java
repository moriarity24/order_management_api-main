package order_management_api.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;
import order_management_api.dto.LoginRequest;
import order_management_api.dto.LoginResponse;


@Service
public class AuthService {
     
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }
        public LoginResponse login(LoginRequest req){
        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword());
       Authentication authentication =  authenticationManager.authenticate(authToken);

        UserDetails user = (UserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(user);
        return new LoginResponse(token,user.getUsername(),user.getAuthorities().stream().map(authority->authority.getAuthority()).collect(Collectors.toList()).toString());
    }
}
