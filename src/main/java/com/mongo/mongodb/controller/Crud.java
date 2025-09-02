package com.mongo.mongodb.controller;

import com.mongo.mongodb.entity.Student;
import com.mongo.mongodb.repository.StudentRepository;
import com.mongo.mongodb.service.DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Crud {
    @Autowired
    DataService dataService;
    @GetMapping("/all")
    public List<Student> returnAllStudents(){
        return dataService.getAllStudents();
    }
    @PostMapping("/add")
    @ResponseStatus(HttpStatus.CREATED)
    public void addStudent(@RequestBody Student student){
        dataService.addStudent(student);
    }
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id){
        return dataService.findStudentById(id);
    }
    @GetMapping("/find/{name}")
    public List<Student> getStudentByName(@PathVariable String name){
        return dataService.findByName(name);
    }
    @PostMapping ("addMultiple")
    public void addMiltipleStudents(@RequestBody List<Student> students){
        dataService.addMultipleStudents(students);

    }

}
