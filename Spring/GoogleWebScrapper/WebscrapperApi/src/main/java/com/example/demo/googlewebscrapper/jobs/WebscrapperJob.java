package com.example.demo.googlewebscrapper.jobs;


import com.example.demo.googlewebscrapper.service.CrowlerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class WebscrapperJob {
    @Autowired
    private CrowlerService crowlerService;

    @Scheduled(cron = "0 0 4 * * *")
    public void executeJob() throws IOException {
        crowlerService.start();
    }
}
