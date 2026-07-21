package order_management_api.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import order_management_api.dto.LoginRequest;
import order_management_api.dto.LoginResponse;
import order_management_api.dto.RegisterRequest;
import order_management_api.model.Role;
import order_management_api.model.User;
import order_management_api.repository.UserRepository;


@Service
public class AuthService {
     
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(AuthenticationManager authenticationManager, JwtService jwtService,
            UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
        public LoginResponse login(LoginRequest req){
        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword());
       Authentication authentication;
       try {
           authentication = authenticationManager.authenticate(authToken);
       } catch (AuthenticationException exception) {
           throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
       }

        UserDetails user = (UserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(user);
        String role = user.getAuthorities().stream()
                .findFirst()
                .map(authority -> authority.getAuthority())
                .orElse("");
        return new LoginResponse(token, user.getUsername(), role);
    }

    public LoginResponse register(RegisterRequest request) {
        String username = request.getUsername().trim();
        if (userRepository.existsByUsername(username)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
        }

        User user = new User(username, passwordEncoder.encode(request.getPassword()), Role.USER);
        User savedUser = userRepository.save(user);
        String token = jwtService.generateToken(savedUser);
        return new LoginResponse(token, savedUser.getUsername(), "ROLE_" + savedUser.getRole().name());
    }
}
