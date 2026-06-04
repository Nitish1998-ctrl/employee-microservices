package com.example.designPatterns.gateway.adapter;

public class AdapterPattern {

    public static void main(String[] args) {

        XmlDataProvider xmlDataProvider = new XmlDataProvider();

        IReports reports = new XmlDataProviderAdapter(xmlDataProvider);

        // 3. Give it some raw data
        String rawData = "Alice:42";

        // 4. Client prints the JSON
        Client client = new Client();

        client.getReport(reports,rawData);
    }
}
