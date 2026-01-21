package com.example.crudmongo.Repository;

import com.example.crudmongo.Entity.Student;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StuRepo extends MongoRepository<Student,Long> {
}
