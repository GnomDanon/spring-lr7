package ru.urfu.registry.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.urfu.registry.dto.StudentRequest;
import ru.urfu.registry.dto.StudentResponse;
import ru.urfu.registry.service.StudentService;

@RestController
@RequestMapping("/api/students")
class StudentController {

	private final StudentService students;

	public StudentController(StudentService students) {
		this.students = students;
	}

	@GetMapping
	public List<StudentResponse> list() {
		return students.list();
	}

	@GetMapping("/{id}")
	public StudentResponse get(@PathVariable @Positive long id) {
		return students.get(id);
	}

	@PostMapping
	public ResponseEntity<StudentResponse> create(@Valid @RequestBody StudentRequest request) {
		StudentResponse result = students.create(request);
		return ResponseEntity.created(URI.create("/api/students/" + result.id())).body(result);
	}

	@PutMapping("/{id}")
	public StudentResponse update(@PathVariable @Positive long id, @Valid @RequestBody StudentRequest request) {
		return students.update(id, request);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable @Positive long id) {
		students.delete(id);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/find")
	public List<Long> findIdsByFacultyAndMinAge(@RequestParam("faculty") String faculty, @RequestParam("minAge") int minAge) {
		return students.findByFacultyAndMinAge(faculty, minAge);
	}
}
