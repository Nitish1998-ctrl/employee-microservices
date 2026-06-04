package com.example.designPatterns.gateway.adapter;

public class Client {

    public void getReport(IReports report, String rawData) {

        System.out.println("Processed JSON: "
                + report.getJsonData(rawData));
    }
}
