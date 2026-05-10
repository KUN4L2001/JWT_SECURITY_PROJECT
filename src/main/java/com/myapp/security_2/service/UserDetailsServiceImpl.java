package com.myapp.security_2.service;

import com.myapp.security_2.dao.UserRepository;
import com.myapp.security_2.entity.User;
import com.myapp.security_2.pojo.UserDetailsImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

	private final UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user = userRepository.findByUsername(username);
		if(user != null){
			return new UserDetailsImpl(user);
		} else {
			throw new UsernameNotFoundException("User not found");
		}
	}
}
