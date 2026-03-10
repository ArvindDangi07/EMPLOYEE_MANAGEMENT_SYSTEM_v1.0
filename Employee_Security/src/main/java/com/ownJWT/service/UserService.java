package com.ownJWT.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ownJWT.Repo.UserRepository;
import com.ownJWT.model.User;

@Service
// UserService implements UserDetailsService so Spring Security can use it for authentication
public class UserService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;



    // 1. Register a new user
    public User getResi(User user) throws Exception {

        if(userRepository.existsByEmail(user.getEmail())) {
            throw new Exception("Email is already registered");
        }

        if(userRepository.existsByPhone(user.getPhone())) {
            throw new Exception("Phone number already registered");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        user.setRole(user.getRole());

        return userRepository.save(user);
    }

    // 2. Fetch all users
    public List<User> getUsers() {

        return userRepository.findAll();
    }


    // 3. Load user for Spring Security
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (optionalUser.isEmpty()) {
            throw new UsernameNotFoundException("User not found with email: " + email);
        }

        User user = optionalUser.get();

        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole()))
        );
    }

            /*
             * NOTE: If you want to access more fields from your User entity
             * (like phone, id, role, status, etc.), you should create your own
             * CustomUserDetails class that implements UserDetails:
             *
             * Example:
             * return new CustomUserDetails(user);
             *
             * This allows Spring Security to use your User entity fully,
             * while still providing the required authentication fields.
             */
        }



