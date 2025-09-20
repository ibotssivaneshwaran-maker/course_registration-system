package com.example.courseRegistrationSystem;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class CourseController {

	@Autowired
	CourseService courseService;
	
	@Autowired
	MyUserdetailService myUserdetailService;

	@GetMapping("courses")
	public List<Course> getCourses() {
		return courseService.AvailableCourse();
	}

	@GetMapping("admin/courses-enrolled")
	public List<CourseRegistered> getEnrolledStudents() {
		return courseService.getEnrolledStudents();
	}
	
	@PostMapping("admin/add")
	public void addUsers(@RequestBody Users s) {
		myUserdetailService.addUsers(s);
	}

	@PostMapping("/course/register")
	public String registerCourse(@RequestParam("name") String name, @RequestParam("emailId") String emailId,
			@RequestParam("courseName") String courseName) {

		courseService.registerCourse(name, emailId, courseName);
		return "Congratulations " + name + ", you have enrolled successfully for " + courseName + " course";
	}

}
