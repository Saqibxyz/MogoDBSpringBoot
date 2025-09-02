package com.mongo.mongodb.repository;

import com.mongo.mongodb.entity.Student;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends MongoRepository<Student,Long> {
    public List<Student> findByName(String name);
}
