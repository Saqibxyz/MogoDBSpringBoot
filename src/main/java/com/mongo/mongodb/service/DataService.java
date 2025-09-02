package com.mongo.mongodb.service;

import com.mongo.mongodb.entity.Student;
import com.mongo.mongodb.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DataService {

    @Autowired
    private StudentRepository studentRepository;
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    public Student findStudentById(Long id) {
        return studentRepository.findById(id)
                .orElse(new Student());
    }
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }
    public void addMultipleStudents(List<Student> students){
        studentRepository.saveAll(students);
    }
    public List<Student> findByName(String name){
       return studentRepository.findByName(name);
    }
}
