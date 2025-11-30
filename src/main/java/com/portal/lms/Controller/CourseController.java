package com.portal.lms.Controller;

import com.portal.lms.Model.Courses;
import com.portal.lms.Model.Users;
import com.portal.lms.Repository.UserRepository;
import com.portal.lms.Service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService cs;
    private final UserRepository ur;
    public CourseController(CourseService cs, UserRepository ur){ this.cs = cs; this.ur = ur; }

    @GetMapping
    public ResponseEntity<List<Courses>> list(){ return ResponseEntity.ok(cs.list()); }

    @GetMapping("/{id}")
    public ResponseEntity<Courses> get(@PathVariable Long id){
        return ResponseEntity.ok(cs.get(id)); }

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_INSTRUCTOR') or hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Courses> create(@RequestBody Courses c, Principal p){
        Users instr = ur.findByEmail(p.getName()).orElseThrow();
        c.setInstructor(instr);
        return ResponseEntity.status(201).body(cs.create(c));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_INSTRUCTOR') or hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Courses> update(@PathVariable Long id, @RequestBody Courses c){
        return ResponseEntity.ok(cs.update(id,c));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_INSTRUCTOR') or hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        cs.delete(id);
        return ResponseEntity.noContent().build();
    }
}
