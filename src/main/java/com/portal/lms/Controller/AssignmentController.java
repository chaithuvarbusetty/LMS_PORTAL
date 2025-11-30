package com.portal.lms.Controller;

import com.portal.lms.Model.Assignment;
import com.portal.lms.Model.Submission;
import com.portal.lms.Repository.AssignmentRepository;
import com.portal.lms.Repository.CourseRepository;
import com.portal.lms.Repository.SubmissionRepository;
import com.portal.lms.Repository.UserRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/assignments")

public class AssignmentController {
    private AssignmentRepository ar;
    private  CourseRepository cr;
    private  SubmissionRepository sr;
    private  UserRepository ur;

    public AssignmentController(AssignmentRepository ar, CourseRepository cr, SubmissionRepository sr, UserRepository ur){
        this.ar = ar; this.cr = cr; this.sr = sr; this.ur = ur;
    }

    @PostMapping("/course/{courseId}")
    public ResponseEntity<Assignment> create(@PathVariable Long courseId, @RequestBody Assignment a){
        a.setCourse(cr.findById(courseId).orElseThrow());
        return ResponseEntity.status(201).body(ar.save(a));
    }

    @PostMapping("/{assignmentId}/submit")
    public ResponseEntity<Submission> submit(@PathVariable Long assignmentId, @RequestBody Submission s, Principal p){
        s.setAssignment(ar.findById(assignmentId).orElseThrow());
        s.setStudent(ur.findByEmail(p.getName()).orElseThrow());
        return ResponseEntity.status(201).body(sr.save(s));
    }

    @GetMapping("/{id}/submissions")
    public ResponseEntity<List<Submission>> subs(@PathVariable Long id){
        return ResponseEntity.ok(sr.findByAssignmentId(id));
    }

    @PostMapping("/submission/{id}/grade")
    public ResponseEntity<Submission> grade(@PathVariable Long id, @RequestParam Double grade, @RequestParam(required=false) String feedback){
        Submission s = sr.findById(id).orElseThrow();
        s.setGrade(grade);
        s.setFeedback(feedback);
        return ResponseEntity.ok(sr.save(s));
    }
}
