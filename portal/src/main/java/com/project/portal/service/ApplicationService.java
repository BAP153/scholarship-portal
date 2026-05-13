package com.project.portal.service;

import com.project.portal.model.Application;
import com.project.portal.repository.ApplicationRepository;
import com.project.portal.repository.ScholarshipRepository;
import com.project.portal.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository repo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private ScholarshipRepository scholarshipRepo;

    public Application apply(Long userId, Long scholarshipId) {

        Application app = new Application();

        app.setUser(userRepo.findById(userId).get());

        app.setScholarship(
                scholarshipRepo.findById(scholarshipId).get()
        );

        app.setStatus("PENDING");

        return repo.save(app);
    }

    public List<Application> getAll() {
        return repo.findAll();
    }

    public List<Application> getByUser(Long userId) {
        return repo.findByUserId(userId);
    }

    public Application updateStatus(Long id, String status) {

        Application app = repo.findById(id).get();

        app.setStatus(status);

        return repo.save(app);
    }
}