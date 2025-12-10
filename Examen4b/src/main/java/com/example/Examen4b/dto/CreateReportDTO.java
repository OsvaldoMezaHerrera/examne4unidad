package com.example.Examen4b.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.Date;

public class CreateReportDTO {
    @NotBlank(message= "Campo obligatorio")
    private String producName;

    @NotBlank(message= "Campo obligatorio")
    private String producDescription;

    @NotBlank(message= "Campo obligatorio")
    private Date ReportDate;

    public CreateReportDTO(String producName, String producDescription, Date reportDate) {
        this.producName = producName;
        this.producDescription = producDescription;
        ReportDate = reportDate;
    }

    public CreateReportDTO() {}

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
