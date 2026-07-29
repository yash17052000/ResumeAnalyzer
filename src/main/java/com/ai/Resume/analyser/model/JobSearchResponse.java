package com.ai.Resume.analyser.model;

import lombok.Data;

import java.util.List;

@Data
public class JobSearchResponse {

    private List<Job> jobs;
    private int job_count;
    private double mean;
}
