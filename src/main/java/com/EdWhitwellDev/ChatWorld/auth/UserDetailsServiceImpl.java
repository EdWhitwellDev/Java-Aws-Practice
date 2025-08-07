package com.EdWhitwellDev.ChatWorld.auth;

import com.EdWhitwellDev.ChatWorld.user.UserCustom;
import com.EdWhitwellDev.ChatWorld.user.UserDTO;
import com.EdWhitwellDev.ChatWorld.user.UserRepository;
import com.EdWhitwellDev.ChatWorld.user.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final PasswordEncoder passwordEncoder;

    private final UserRepository userRepository;


    public UserDetailsServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        UserCustom user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + email));
        return new org.springframework.security.core.userdetails.User(user.getEmail(), user.getHashedPassword(), new ArrayList<>());
    }

    public UserDTO createUser(SignupRequest signupRequest) {
        UserCustom newUser = new UserCustom();
        newUser.setUsername(signupRequest.name());
        newUser.setEmail(signupRequest.email());
        newUser.setHashedPassword(passwordEncoder.encode(signupRequest.password())); // Password should be hashed before saving
        return UserMapper.toDTO(userRepository.save(newUser));
    }
}
