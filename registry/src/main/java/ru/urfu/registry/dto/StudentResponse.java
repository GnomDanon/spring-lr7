package ru.urfu.registry.dto;

import ru.urfu.registry.model.Student;

public record StudentResponse(Long id, String name, String surname, String faculty, int age) {

	public static StudentResponse from(Student student) {
		return new StudentResponse(
				student.getId(), student.getName(), student.getSurname(),
				student.getFaculty(), student.getAge());
	}
}
