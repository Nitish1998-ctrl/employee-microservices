//package com.example.jobRunner;
//
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.batch.core.Job;
//import org.springframework.batch.core.JobParameters;
//import org.springframework.batch.core.JobParametersBuilder;
//import org.springframework.batch.core.launch.JobLauncher;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//import org.springframework.beans.factory.annotation.Qualifier;
//
//@Component
//@RequiredArgsConstructor
//@Qualifier("statementJob")
//public class StatementJobRunner implements CommandLineRunner {
//
//
//    private final JobLauncher jobLauncher;
//
//    private final Job statementJob;
//
//    @Override
//    public void run(String... args) throws Exception {
//        JobParameters parameters =
//                new JobParametersBuilder()
//
//                        .addLong(
//                                "time",
//                                System.currentTimeMillis()
//                        )
//
//                        .toJobParameters();
//
//        jobLauncher.run(
//                statementJob,
//                parameters
//        );
//    }
//}
