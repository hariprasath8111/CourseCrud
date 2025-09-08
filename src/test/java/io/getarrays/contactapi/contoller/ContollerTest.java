package io.getarrays.contactapi.contoller;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import io.getarrays.contactapi.Contoller;
import io.getarrays.contactapi.Course;
import io.getarrays.contactapi.CourseRepository;

@ExtendWith(MockitoExtension.class)
public class ContollerTest {

	@InjectMocks
	private Contoller contoller;

	@Mock
	private CourseRepository courseRepository;

	@BeforeEach
	public void setup() {
	}

	@Test
	public void addCourseAddSuccessful() {
		Course course = new Course();
		course.setName("Python");
		course.setDescription("Prgraom");
		Mockito.when(courseRepository.save(course)).thenReturn(course);
		Course addedcourse = contoller.addCourse(course);
		Assertions.assertEquals("Python", addedcourse.getName());
		Mockito.verify(courseRepository).save(course);

	}

}
