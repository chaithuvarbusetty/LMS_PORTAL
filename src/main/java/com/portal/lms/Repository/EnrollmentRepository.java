package com.portal.lms.Repository;

import com.portal.lms.Model.Courses;
import com.portal.lms.Model.Enrollment;
import com.portal.lms.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    Optional<Enrollment> findByUserAndCourse(Users user, Courses course);
    List<Enrollment> findByUser(Users user);
}
