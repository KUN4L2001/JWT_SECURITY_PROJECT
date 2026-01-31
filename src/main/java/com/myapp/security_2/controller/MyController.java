package com.myapp.security_2.controller;

import com.myapp.security_2.JwtToken;
import com.myapp.security_2.payload.JwtAuthRequest;
import com.myapp.security_2.payload.JwtAuthResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController()
@RequestMapping("/api")
public class MyController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtToken jwtToken;

    @PostMapping("/login")
    public ResponseEntity<JwtAuthResponse> login(@RequestBody JwtAuthRequest jwtAuthRequest){
        String username = jwtAuthRequest.getUsername();
        String password = jwtAuthRequest.getPassword();

        UserDetails userDetails = authenticate(username,password);
        //Generate token on the basis of UserDetails Object
        String myToken = jwtToken.generateMyToken(userDetails);

        JwtAuthResponse jwtAuthResponse = new JwtAuthResponse();
        jwtAuthResponse.setToken(myToken);
        return new ResponseEntity<>(jwtAuthResponse, HttpStatus.OK);
    }

    private UserDetails authenticate(String username, String password) {
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(username,password);
        Authentication authentication = authenticationManager.authenticate(usernamePasswordAuthenticationToken);
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        return userDetails;
    }

    @PreAuthorize("hasRole('MEMBER')")
    @GetMapping("/member")
    public void member(){

    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public void admin(){

    }
}
