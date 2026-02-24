package com.symptomassistant.symptom_assistant.auth;

import com.symptomassistant.symptom_assistant.auth.dto.LoginDto;
import com.symptomassistant.symptom_assistant.auth.dto.SignUpDto;
import com.symptomassistant.symptom_assistant.auth.dto.SignUpResponseDto;
import com.symptomassistant.symptom_assistant.auth.jwt.JwtService;
import com.symptomassistant.symptom_assistant.user.UserService;
import com.symptomassistant.symptom_assistant.user.entity.User;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            UserService userService,
            PasswordEncoder passwordEncoder
    ) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDto req, HttpServletResponse res) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        req.username(),
                        req.password()
                )
        );

        String role = auth.getAuthorities().iterator().next().getAuthority();
        String accessToken = jwtService.generateAccessToken(req.username(), role);
        String refreshToken = jwtService.generateRefreshToken(req.username(), role);

        setCookies(res, "access", accessToken);
        setCookies(res, "refresh", refreshToken);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/sign-up")
    public ResponseEntity<?> signUp(@RequestBody SignUpDto req, HttpServletResponse res) {
        if (this.userService.findByUsername(req.username()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "User already exists");
        }

        String hashed = passwordEncoder.encode(req.password());
        User user = this.userService.create(req.username(), hashed, req.role());

        String accessToken = jwtService.generateAccessToken(req.username(), user.getRole().toString());
        String refreshToken = jwtService.generateRefreshToken(req.username(), user.getRole().toString());

        setCookies(res, "access", accessToken);
        setCookies(res, "refresh", refreshToken);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new SignUpResponseDto(user.getId(), user.getUsername(), user.getRole()));
    }

    private void setCookies(HttpServletResponse res, String name, String value) {
        Cookie cookie = new Cookie(name, value);
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        res.addCookie(cookie);
    }
}
