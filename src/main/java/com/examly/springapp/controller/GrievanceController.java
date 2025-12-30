package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.service.GrievanceService;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {

    @Autowired
    private GrievanceService grievanceService;

    @PostMapping
    public ResponseEntity<Grievance> createGrievance(@RequestBody(required = false) Grievance grievance) {
        if (grievance == null) {
            return ResponseEntity.badRequest().build();
        }
        Grievance savedGrievance = grievanceService.saveGrievance(grievance);
        return new ResponseEntity<>(savedGrievance, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Grievance>> getAllGrievances() {
        List<Grievance> grievances = grievanceService.getAllGrievances();
        if (grievances.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(grievances);
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getGrievanceById(@PathVariable Long id) {
        Grievance grievance = grievanceService.getGrievanceById(id);
        if (grievance == null) {
            return new ResponseEntity<>("Grievance not found", HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok("Grievance found");
    }

    @PutMapping("/{id}")
    public ResponseEntity<Grievance> updateGrievance(@PathVariable Long id, @RequestBody Grievance grievance) {
        Grievance updatedGrievance = grievanceService.updateGrievance(id, grievance);
        if (updatedGrievance != null) {
            return ResponseEntity.ok(updatedGrievance);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGrievance(@PathVariable Long id) {
        grievanceService.deleteGrievance(id);
        return ResponseEntity.noContent().build();
    }
}
