package kh.com.kshrd.spring_data_jpa.service;

import jakarta.persistence.EntityNotFoundException;
import kh.com.kshrd.spring_data_jpa.model.Teacher;
import kh.com.kshrd.spring_data_jpa.model.dto.request.TeacherRequest;
import kh.com.kshrd.spring_data_jpa.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;

    @Override
    public Teacher createTeacher(TeacherRequest teacherRequest) {
        Teacher teacher = new Teacher();
        teacher.setFullName(teacherRequest.getFullName());
        teacher.setEmail(teacherRequest.getEmail());
        teacher.setPhoneNumber(teacherRequest.getPhoneNumber());
        return teacherRepository.save(teacher);
    }

    @Override
    public List<Teacher> getAllTeachers(int page, int size, String sortBy, Sort.Direction direction) {
        Pageable pageable = PageRequest.of(page, size, direction, sortBy);
        Page<Teacher> teachers = teacherRepository.findAll(pageable);
        return teachers.getContent();
    }

    @Override
    public Teacher getTeacherById(Long id) {
        return teacherRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Teacher not found")
        );
    }


}
