package com.example.courseRegistrationSystem;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class Main {

	public static void main(String[] args) {
		BCryptPasswordEncoder bCryptPasswordEncoder=new BCryptPasswordEncoder(12);
		String admin="1234user";
		String ans= bCryptPasswordEncoder.encode(admin);
		System.out.println(ans+":");
	}

}
