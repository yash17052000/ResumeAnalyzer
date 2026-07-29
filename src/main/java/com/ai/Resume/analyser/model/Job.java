package com.ai.Resume.analyser.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Job {
    private Long id;
    private String title;
    private String description;
    private String url;

    @JsonProperty("company_name")
    private String companyName;
    @JsonProperty("candidate_required_location")
    private  String location;
    private String salary;


}
