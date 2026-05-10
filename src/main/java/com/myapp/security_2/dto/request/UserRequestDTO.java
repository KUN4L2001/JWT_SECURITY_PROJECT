package com.myapp.security_2.dto.request;

import java.util.List;
import lombok.Data;

@Data
public class UserRequestDTO {
	private Long id;
	private String username;
	private String password;
	private List<String> roles;
}
