package com.example.courseRegistrationSystem;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

	@Autowired
	CourseRepository courseRepository;

	@Autowired
	CourseRegisteredRepository courseRegisteredRepository;

	public List<Course> AvailableCourse() {

		return courseRepository.findAll();
	}

	public List<CourseRegistered> getEnrolledStudents() {

		return courseRegisteredRepository.findAll();
	}

	public void registerCourse(String name, String emailId, String courseName) {
		CourseRegistered courseRegister = new CourseRegistered(name, emailId, courseName);
		courseRegisteredRepository.save(courseRegister);
	}

}
