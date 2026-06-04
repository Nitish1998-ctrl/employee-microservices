//package com.example.jobRunner;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.batch.core.Job;
//import org.springframework.batch.core.JobParameters;
//import org.springframework.batch.core.JobParametersBuilder;
//import org.springframework.batch.core.launch.JobLauncher;
//import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//@Component
//@RequiredArgsConstructor
//@Qualifier("salaryJob")
//public class SalaryJobRunner implements CommandLineRunner {
//
//
//    private final JobLauncher jobLauncher;
//
//    private final Job salaryJob;
//
//
//    @Override
//    public void run(String... args) throws Exception {
//
//        JobParameters params =
//                new JobParametersBuilder()
//
//                        .addLong(
//                                "startAt",
//                                System.currentTimeMillis()
//                        )
//
//                        .toJobParameters();
//
//        jobLauncher.run(
//                salaryJob,
//                params
//        );
//    }
//}
