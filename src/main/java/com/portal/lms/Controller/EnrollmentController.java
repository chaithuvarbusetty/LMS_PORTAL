package com.portal.lms.Controller;

import com.portal.lms.Model.Courses;
import com.portal.lms.Model.Enrollment;
import com.portal.lms.Model.Users;
import com.portal.lms.Repository.CourseRepository;
import com.portal.lms.Repository.EnrollmentRepository;
import com.portal.lms.Repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/enroll")
public class EnrollmentController {
    private final EnrollmentRepository er;
    private final UserRepository ur;
    private final CourseRepository cr;

    public EnrollmentController(EnrollmentRepository er, UserRepository ur, CourseRepository cr){
        this.er = er; this.ur = ur; this.cr = cr;
    }

    @PostMapping("/{courseId}")
    public ResponseEntity<?> enroll(@PathVariable Long courseId, Principal p){
        Users u = ur.findByEmail(p.getName()).orElseThrow();
        Courses c = cr.findById(courseId).orElseThrow();
        if (er.findByUserAndCourse(u,c).isPresent()) return ResponseEntity.badRequest().body("Already enrolled");
        Enrollment e = new Enrollment();
        e.setUser(u); e.setCourse(c); e.setProgress(0.0);
        er.save(e);
        return ResponseEntity.ok(e);
    }

    @GetMapping("/me")
    public ResponseEntity<List<Enrollment>> myEnrollments(Principal p){
        Users u = ur.findByEmail(p.getName()).orElseThrow();
        return ResponseEntity.ok(er.findByUser(u));
    }
}
