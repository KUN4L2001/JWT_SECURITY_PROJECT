package com.myapp.security_2.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponse {
	private String jwt;
}
