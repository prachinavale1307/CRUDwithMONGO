package com.example.crudmongo.Controller;


import com.example.crudmongo.Entity.Student;
import com.example.crudmongo.Service.StuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")

public class StuController {

    @Autowired
    private StuService service;
    @PostMapping
    public Student addstudent(@RequestBody Student student){
        return service.add(student);
    }
    @GetMapping
    public List<Student> showallstudent(){
        return service.showall();


    }
    @GetMapping("/{id}")
    public Student showbyid(@PathVariable Long id){
        return service.findbyid(id);
    }
    @DeleteMapping("/{id}")
    public void deletebyid(@PathVariable Long id){
        service.deletebyid(id);
    }

    @PutMapping("/{id}")
    public Student updatestudent(@PathVariable Long id,@RequestBody Student student){
        return service.updatebyid(id,student);
    }
}
