package kh.com.kshrd.spring_data_jpa.controller;

import io.swagger.v3.oas.annotations.Operation;
import kh.com.kshrd.spring_data_jpa.model.Teacher;
import kh.com.kshrd.spring_data_jpa.model.dto.request.TeacherRequest;
import kh.com.kshrd.spring_data_jpa.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/teachers")
public class TeacherController {

    private final TeacherService teacherService;

    @PostMapping
    public ResponseEntity<Teacher> createTeacher(@RequestBody TeacherRequest teacherRequest) {
        Teacher teacher = teacherService.createTeacher(teacherRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(teacher);
    }

    @GetMapping
    public List<Teacher> getAllTeachers(@RequestParam int page, @RequestParam int size, @RequestParam String sortBy,@RequestParam Sort.Direction direction){
        return teacherService.getAllTeachers(page,size,sortBy,direction);
    }

    @GetMapping("/{id}")
    public Teacher getTeacherById(@PathVariable Long id){
        return teacherService.getTeacherById(id);
    }

}
