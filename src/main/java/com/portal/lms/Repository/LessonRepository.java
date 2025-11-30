package com.portal.lms.Repository;

import com.portal.lms.Model.Lessons;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LessonRepository extends JpaRepository<Lessons, Long> {

}
