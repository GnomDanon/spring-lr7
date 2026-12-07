package ru.urfu.mongodemo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import ru.urfu.mongodemo.model.StudentProfile;

public interface StudentProfileRepository extends MongoRepository<StudentProfile, Long> {
}
