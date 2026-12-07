package ru.urfu.registry;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import ru.urfu.registry.dto.StudentResponse;
import ru.urfu.registry.service.StudentService;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class RegistryStartupTest {

	@Autowired
	private StudentService students;

	@Test
	void loadsThreeSeedRecords() {
		assertThat(students.list()).extracting(StudentResponse::id).containsExactly(1L, 2L, 3L);
	}
}
