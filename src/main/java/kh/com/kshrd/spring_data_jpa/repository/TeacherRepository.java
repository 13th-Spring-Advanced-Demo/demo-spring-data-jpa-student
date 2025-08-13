package kh.com.kshrd.spring_data_jpa.repository;

import kh.com.kshrd.spring_data_jpa.model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {
}
