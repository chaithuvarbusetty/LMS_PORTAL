package com.portal.lms.Service;

import com.portal.lms.Model.Courses;
import com.portal.lms.Repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    private CourseRepository cr;
    public CourseService(CourseRepository cr){ this.cr = cr; }

    public Courses create(Courses c){ return cr.save(c); }
    public Courses update(Long id, Courses c){
        Courses ex = cr.findById(id).orElseThrow();
        ex.setTitle(c.getTitle()); ex.setDescription(c.getDescription());
        return cr.save(ex);
    }
    public void delete(Long id){ cr.deleteById(id); }
    public List<Courses> list(){ return cr.findAll(); }
    public Courses get(Long id){ return cr.findById(id).orElseThrow(); }
}