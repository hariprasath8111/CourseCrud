package io.getarrays.contactapi;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/courses")

public class Contoller {

	@Autowired
	private CourseRepository courseRepository;

	@GetMapping
	public Iterable<Course> getCourses() {
		return courseRepository.findAll();
	}

	@GetMapping("{id}")
	public Optional<Course> getCourse(@PathVariable Long id) {
		return courseRepository.findById(id);
	}

	@PostMapping
	public Course addCourse(@RequestBody Course course) {
		return courseRepository.save(course);
	}

	@DeleteMapping("/{id}")
	public void deleteCourse(@PathVariable Long id) {
		courseRepository.deleteById(id);
	}

}
