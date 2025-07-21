//package com.myapp.security_2;
//
//import java.util.Collection;
//import java.util.HashSet;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//
//import com.example.demo.dao.UserRepository;
//import com.example.demo.entity.User;
//
//public class UserDetailsImpl implements UserDetails{
//
//	private User user;
//
//	public UserDetailsImpl(User user) {
//		this.user = user;
//	}
//
//	@Override
//	public Collection<? extends GrantedAuthority> getAuthorities() {
//		HashSet<SimpleGrantedAuthority> hs = new HashSet<>();
//		hs.add(new SimpleGrantedAuthority(user.getRole()));
//		return hs;
//	}
//
//	@Override
//	public String getPassword() {
//
//		return user.getPassword();
//	}
//
//	@Override
//	public String getUsername() {
//
//		return user.getUsername();
//	}
//
//	@Override
//	public boolean isAccountNonExpired() { //1 YRS PACKAGE
//		// TODO Auto-generated method stub
//		return true;
//	}
//
//	@Override
//	public boolean isAccountNonLocked() { //2 MON
//		// TODO Auto-generated method stub
//		return true;
//	}
//
//	@Override
//	public boolean isCredentialsNonExpired() {
//		// TODO Auto-generated method stub
//		return true;
//	}
//
//	@Override
//	public boolean isEnabled() {
//		// TODO Auto-generated method stub
//		return true;
//	}
//
//}
