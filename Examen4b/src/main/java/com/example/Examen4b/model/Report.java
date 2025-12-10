package com.example.Examen4b.model;

import java.util.Date;

public class Report {
    private Long id;
    private String producName;
    private String producDescription;
    private Date ReportDate;

    public Report(){}

    public Report(Long id, String producName, String producDescription, Date ReportDate) {
        this.id = id;
        this.producName = producName;
        this.producDescription = producDescription;
        this.ReportDate = ReportDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProducName() {
        return producName;
    }

    public void setProducName(String producName) {
        this.producName = producName;
    }

    public String getProducDescription() {
        return producDescription;
    }

    public void setProducDescription(String producDescription) {
        this.producDescription = producDescription;
    }

    public Date getReportDate() {
        return ReportDate;
    }

    public void setReportDate(Date reportDate) {
        ReportDate = reportDate;
    }
}
