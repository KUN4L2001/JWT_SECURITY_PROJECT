package com.myapp.security_2.controller;

import com.myapp.security_2.dto.request.LoginRequest;
import com.myapp.security_2.dto.request.UserRequestDTO;
import com.myapp.security_2.dto.response.LoginResponse;
import com.myapp.security_2.service.UMService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class UMController {

	private final UMService umService;

	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest){
		return umService.login(loginRequest.getUsername(), loginRequest.getPassword());
	}

	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody UserRequestDTO userRequestDTO){
		return umService.register(userRequestDTO);
	}

	@PostMapping("/member")
	@PreAuthorize("hasRole('MEMBER')")
	public ResponseEntity<String> getMember(){
		return ResponseEntity.ok("Member");
	}

	@PostMapping("/admin")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> getAdmin(){
		return ResponseEntity.ok("Admin");
	}

	@PostMapping("/private")
	public ResponseEntity<String> getPrivate(){
		return ResponseEntity.ok("Private API");
	}
}
