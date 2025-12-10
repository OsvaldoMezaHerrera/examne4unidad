package com.example.Examen4b.controller;

import com.example.Examen4b.dto.CreateReportDTO;
import com.example.Examen4b.model.Report;
import com.example.Examen4b.service.ReportService;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
public class ReportController {

    private ReportService service;
    public ReportController(ReportService reportService) {
        this.service = reportService;
    }

    @PostMapping("/report")
    public ResponseEntity<Report> save(@RequestBody CreateReportDTO dto) {
        Report saved = service.save(dto);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/{id}")
    public Optional<Report> getReport(@PathVariable Long id){
        return service.findById(id);
    }

}
