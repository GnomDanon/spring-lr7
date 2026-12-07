package ru.urfu.registry.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "students")
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 60)
	private String name;

	@Column(nullable = false, length = 60)
	private String surname;

	@Column(nullable = false, length = 40)
	private String faculty;

	@Column(nullable = false)
	private int age;

	protected Student() {
	}

	public Student(String name, String surname, String faculty, int age) {
		changeDetails(name, surname, faculty, age);
	}

	public void changeDetails(String name, String surname, String faculty, int age) {
		this.name = name;
		this.surname = surname;
		this.faculty = faculty;
		this.age = age;
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getSurname() {
		return surname;
	}

	public String getFaculty() {
		return faculty;
	}

	public int getAge() {
		return age;
	}
}
