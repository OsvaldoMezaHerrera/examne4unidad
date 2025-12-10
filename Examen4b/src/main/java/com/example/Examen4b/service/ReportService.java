package com.example.Examen4b.service;

import com.example.Examen4b.dto.CreateReportDTO;
import com.example.Examen4b.model.Report;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ReportService {

    private final Map<Long, Report> storage = new LinkedHashMap<>();
    private final AtomicLong idGen =  new AtomicLong(1);

    public Report save(CreateReportDTO dto) {
        Long id = idGen.incrementAndGet();
        Report report = new Report(id, dto.getProducName(), dto.getProducDescription(), dto.getReportDate());
        storage.put(id, report);
        return report;
    }

    public Optional<Report> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public List<Report> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Report update(Report report) {
        return storage.put(report.getId(), report);
    }

    public boolean delete(Long id) {
        if (storage.containsKey(id)) {
            storage.remove(id);
            return true;
        }
        return false;
    }
}
