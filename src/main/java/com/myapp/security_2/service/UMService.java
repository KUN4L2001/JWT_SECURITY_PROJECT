package com.myapp.security_2.service;

import java.util.ArrayList;
import java.util.List;

import com.myapp.security_2.dao.UserRepository;
import com.myapp.security_2.dto.request.UserRequestDTO;
import com.myapp.security_2.dto.response.LoginResponse;
import com.myapp.security_2.entity.Roles;
import com.myapp.security_2.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UMService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final TokenService tokenService;
	private final AuthenticationService authenticationService;

	public ResponseEntity<String> register(UserRequestDTO userRequestDTO) {
		List<Roles> roles = new ArrayList<>();

		for (String role : userRequestDTO.getRoles()){
			Roles r = Roles.builder()
					.name(role)
					.build();
			roles.add(r);
		}

		User user = User.builder()
				.username(userRequestDTO.getUsername())
				.password(passwordEncoder.encode(userRequestDTO.getPassword()))
				.roles(roles)
				.enabled(true)
				.accountNonExpired(true)
				.accountNonLocked(true)
				.credentialsNonExpired(true)
				.build();

		userRepository.save(user);

		return ResponseEntity.ok("User saved successfully");
	}

	public ResponseEntity<LoginResponse> login(String username, String password) {
		UserDetails userDetails = authenticationService.authenticate(username, password);
		String jwt = tokenService.generateToken(userDetails);

		LoginResponse loginResponse = LoginResponse.builder()
				.jwt(jwt)
				.build();
		return new ResponseEntity<>(loginResponse, HttpStatus.OK);
	}


}
