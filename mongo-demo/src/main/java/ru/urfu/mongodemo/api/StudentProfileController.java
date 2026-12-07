package ru.urfu.mongodemo.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import ru.urfu.mongodemo.repository.StudentProfileRepository;
import ru.urfu.mongodemo.model.Contacts;
import ru.urfu.mongodemo.model.StudentProfile;

@RestController
@RequestMapping("/api/profiles")
class StudentProfileController {

	private final StudentProfileRepository profiles;

	public StudentProfileController(StudentProfileRepository profiles) {
		this.profiles = profiles;
	}

	@PutMapping("/{id}")
	public StudentProfile put(@PathVariable @Positive long id, @Valid @RequestBody ProfileRequest request) {
		// ЛР 7: сохраните профиль через репозиторий.
		return profiles.save(new StudentProfile(id, request.contacts(), request.interests()));
	}

	@GetMapping("/{id}")
	public StudentProfile get(@PathVariable @Positive long id) {
		// ЛР 7: найдите профиль и верните 404 при отсутствии записи.
		return profiles.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
	}

	public record ProfileRequest(
			@NotNull @Valid Contacts contacts,
			@NotNull @Size(max = 8) List<@NotBlank @Size(max = 40) String> interests) {
	}
}
