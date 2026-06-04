//package com.example.Employee;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.batch.core.Job;
//import org.springframework.batch.core.JobParameters;
//import org.springframework.batch.core.JobParametersBuilder;
//import org.springframework.batch.core.launch.JobLauncher;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//@Component
//@RequiredArgsConstructor
//@Qualifier("employeeJob")
//public class BatchRunner implements CommandLineRunner {
//
//    private final JobLauncher jobLauncher;
//
//    private final Job employeeJob;
//
//    @Override
//    public void run(String... args) throws Exception {
//
//        JobParameters params =
//                new JobParametersBuilder()
//                        .addLong(
//                                "time",
//                                System.currentTimeMillis()
//                        )
//                        .toJobParameters();
//
//                new JobParametersBuilder()
//                        .addString("job", "employee-import")
//                        .toJobParameters();
//
//        jobLauncher.run(employeeJob, params);
//
//        System.out.println("BATCH JOB STARTED");
//    }
//
//    }
