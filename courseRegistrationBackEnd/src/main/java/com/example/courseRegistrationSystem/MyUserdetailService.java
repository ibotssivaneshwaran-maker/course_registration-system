package com.example.courseRegistrationSystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class MyUserdetailService implements UserDetailsService {

	@Autowired
	StudentRepo repo;
	
	BCryptPasswordEncoder bCryptPasswordEncoder=new BCryptPasswordEncoder(12);
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Users users = repo.getByusername(username);
		
		if(users==null) {
			throw new UsernameNotFoundException("User not found");
		}
		return new UserPrincipal(users);
	}

	public void addUsers(Users user) {
		user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
		repo.save(user);
	}

}
