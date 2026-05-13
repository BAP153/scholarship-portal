package com.project.portal.controller;

import com.project.portal.model.Application;
import com.project.portal.service.ApplicationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin
public class ApplicationController {

    @Autowired
    private ApplicationService service;

    @PostMapping
    public Application apply(@RequestParam Long userId,
                             @RequestParam Long scholarshipId) {

        return service.apply(userId, scholarshipId);
    }

    @GetMapping
    public List<Application> getAll() {
        return service.getAll();
    }

    @GetMapping("/user/{userId}")
    public List<Application> getUserApplications(
            @PathVariable Long userId) {

        return service.getByUser(userId);
    }

    @PutMapping("/{id}/status")
    public Application updateStatus(@PathVariable Long id,
                                    @RequestParam String status) {

        return service.updateStatus(id, status);
    }
}