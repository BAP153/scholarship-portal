package com.project.portal.service;

import com.project.portal.model.Scholarship;
import com.project.portal.repository.ScholarshipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScholarshipService {

    @Autowired
    private ScholarshipRepository repo;

    public Scholarship addScholarship(Scholarship scholarship) {
        return repo.save(scholarship);
    }

    public List<Scholarship> getAllScholarships() {
        return repo.findAll();
    }

    public void deleteScholarship(Long id) {
        repo.deleteById(id);
    }
}