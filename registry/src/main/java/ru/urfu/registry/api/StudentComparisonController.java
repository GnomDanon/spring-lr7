package ru.urfu.registry.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.urfu.registry.repository.StudentRepository;
import ru.urfu.registry.repository.StudentSqlQueries;
import ru.urfu.registry.model.Student;

@RestController
public class StudentComparisonController {

	private final StudentSqlQueries sql;
	private final StudentRepository students;

	public StudentComparisonController(StudentSqlQueries sql, StudentRepository students) {
		this.sql = sql;
		this.students = students;
	}

	@GetMapping("/api/lab07/compare")
	public Comparison compare(@RequestParam @NotBlank @Size(max = 40) String faculty) {
		return new Comparison(sql.findIdsByFaculty(faculty),
				students.findIdsByFacultyJpql(faculty),
				students.findByFacultyOrderById(faculty).stream().map(Student::getId).toList());
	}

	public record Comparison(List<Long> jdbc, List<Long> jpql, List<Long> derived) {
	}
}
