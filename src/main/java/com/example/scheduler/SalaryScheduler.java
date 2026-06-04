//package com.example.scheduler;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.batch.core.Job;
//import org.springframework.batch.core.JobParameters;
//import org.springframework.batch.core.JobParametersBuilder;
//import org.springframework.batch.core.launch.JobLauncher;
//import org.springframework.scheduling.annotation.EnableScheduling;
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Component;
//
//@Component
//@RequiredArgsConstructor
//@EnableScheduling
//public class SalaryScheduler {
//
//    private final JobLauncher jobLauncher;
//
//    private final Job salaryJob;
//
//    @Scheduled(cron = "0 0 2 * * *")
//    public void runJob()
//            throws Exception {
//
//        JobParameters params =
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
//                salaryJob,
//                params
//        );
//
//        System.out.println(
//                "Salary Batch Started"
//        );
//    }
//}
