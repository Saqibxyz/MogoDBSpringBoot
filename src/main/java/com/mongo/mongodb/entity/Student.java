package com.mongo.mongodb.entity;

import org.springframework.data.annotation.Id;

import java.lang.annotation.Documented;
public class Student {
//    @Id
//    Long Id;
    String name;
    int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

//    public Long getId() {
//        return Id;
//    }
//
//    public void setId(Long id) {
//        Id = id;
//    }
}
