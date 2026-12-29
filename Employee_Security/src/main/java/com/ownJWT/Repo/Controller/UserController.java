package com.ownJWT.Repo.Controller;

import java.util.List;
import java.util.Optional;
import com.ownJWT.Response.UserResponse;
import com.ownJWT.Response.UserResponse;
import com.ownJWT.Repo.UserRepository;
import com.ownJWT.model.ForgotRequest;
import com.ownJWT.service.ForgotPasswordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.ownJWT.Helper.UtilOjwtHelper;
import com.ownJWT.Response.OjwtResponse;
import com.ownJWT.model.User;
import com.ownJWT.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private UtilOjwtHelper utilOjwtHelper;

    @Autowired
    private UserRepository userRepository;




    // 1. New User Registration
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody User user, BindingResult result)
    {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(result.getAllErrors());
        }

        try {
            User savedUser = userService.getResi(user);
            return ResponseEntity.of(Optional.of(savedUser));

        } catch (Exception e) {        	
            //System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong!");
        }
    }



    // 2. Fetch All Users
    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> fetchUsers() {

        List<UserResponse> list = userService.getUsers();

        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(list);
    }



    // 3. Login (JWT)
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {

        try {

            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            user.getEmail(),
                            user.getPassword()
                    )
            );

        } catch (BadCredentialsException e) {
            return ResponseEntity.status(401).body("Invalid Credentials");
        }

        User userEntity = userRepository
                .findByEmail(user.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = utilOjwtHelper.generateToken(
                userEntity.getEmail(),
                userEntity.getRole()
        );

        return ResponseEntity.ok(new OjwtResponse(token));
    }

}
