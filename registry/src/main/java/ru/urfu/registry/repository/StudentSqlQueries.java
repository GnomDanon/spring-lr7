package ru.urfu.registry.repository;

import java.util.List;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class StudentSqlQueries {

	private final JdbcClient jdbc;

	public StudentSqlQueries(JdbcClient jdbc) {
		this.jdbc = jdbc;
	}

	public List<Long> findIdsByFaculty(String faculty) {
		// ЛР 7: выполните SQL через jdbc и верните список идентификаторов.
		return jdbc.sql("""
						select id from students where faculty = :faculty order by id
						""")
				.param("faculty", faculty)
				.query(Long.class)
				.list();
	}
}
