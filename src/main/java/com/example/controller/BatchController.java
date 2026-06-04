package com.example.controller;

import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/batch")
public class BatchController {


    private final JobLauncher jobLauncher;
    private final Job employeeJob;
    private final Job salaryJob;
    private final Job emiJob;
    private final Job statementJob;
    private final Job balanceJob;

    public BatchController(
            JobLauncher jobLauncher,
            @Qualifier("employeeJob") Job employeeJob,
            @Qualifier("salaryJob") Job salaryJob,
            @Qualifier("emiJob") Job emiJob,
            @Qualifier("statementJob") Job statementJob,
            @Qualifier("balanceJob") Job balanceJob) {

        this.jobLauncher = jobLauncher;
        this.employeeJob = employeeJob;
        this.salaryJob = salaryJob;
        this.emiJob = emiJob;
        this.statementJob = statementJob;
        this.balanceJob = balanceJob;
    }

    // Employee Import
    @PostMapping("/employee")
    public String runEmployeeJob() throws Exception {

        JobParameters params =
                new JobParametersBuilder()
                        .addLong("time",
                                System.currentTimeMillis())
                        .toJobParameters();

        jobLauncher.run(employeeJob, params);

        return "Employee Batch Started";
    }

    // Salary Processing
    @PostMapping("/salary")
    public String runSalaryJob() throws Exception {

        JobParameters params =
                new JobParametersBuilder()
                        .addLong("time",
                                System.currentTimeMillis())
                        .toJobParameters();

        jobLauncher.run(salaryJob, params);

        return "Salary Batch Started";
    }

    // EMI Calculation
    @PostMapping("/emi")
    public String runEmiJob() throws Exception {

        JobParameters params =
                new JobParametersBuilder()
                        .addLong("time",
                                System.currentTimeMillis())
                        .toJobParameters();

        jobLauncher.run(emiJob, params);

        return "EMI Batch Started";
    }

    // Statement Generation
    @PostMapping("/statement")
    public String runStatementJob() throws Exception {

        JobParameters params =
                new JobParametersBuilder()
                        .addLong("time",
                                System.currentTimeMillis())
                        .toJobParameters();

        jobLauncher.run(statementJob, params);

        return "Statement Batch Started";
    }

    // Balance Update
    @PostMapping("/balance")
    public String runBalanceJob() throws Exception {

        JobParameters params =
                new JobParametersBuilder()
                        .addLong("time",
                                System.currentTimeMillis())
                        .toJobParameters();

        jobLauncher.run(balanceJob, params);

        return "Balance Update Batch Started";
    }
}
