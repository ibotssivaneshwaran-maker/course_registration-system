package com.example.courseRegistrationSystem;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepo extends JpaRepository<Users,Integer>{

	Users getByusername(String username);
}
