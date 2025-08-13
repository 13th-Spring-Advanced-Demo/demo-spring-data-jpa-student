package kh.com.kshrd.spring_data_jpa.service;

import kh.com.kshrd.spring_data_jpa.model.Teacher;
import kh.com.kshrd.spring_data_jpa.model.dto.request.TeacherRequest;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface TeacherService {
    Teacher createTeacher(TeacherRequest teacherRequest);

    List<Teacher> getAllTeachers(int page, int size, String sortBy, Sort.Direction direction);

    Teacher getTeacherById(Long id);
}
