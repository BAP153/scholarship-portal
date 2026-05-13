package com.project.portal.controller;

import com.project.portal.model.Scholarship;
import com.project.portal.service.ScholarshipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/scholarships")
@CrossOrigin
public class ScholarshipController {

    @Autowired
    private ScholarshipService service;

    @PostMapping
    public Scholarship addScholarship(@RequestBody Scholarship scholarship) {
        return service.addScholarship(scholarship);
    }

    @GetMapping
    public List<Scholarship> getAllScholarships() {
        return service.getAllScholarships();
    }

    @DeleteMapping("/{id}")
    public String deleteScholarship(@PathVariable Long id) {
        service.deleteScholarship(id);
        return "Scholarship Deleted";
    }
}