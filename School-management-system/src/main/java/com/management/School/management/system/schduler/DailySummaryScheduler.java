package com.management.School.management.system.schduler;

import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@EnableScheduling
public class DailySummaryScheduler {
    // This method will run every 10 seconds
    @Scheduled(fixedRate = 10000)
    public void reportCurrentTime() {
        System.out.println("Scheduled Task - Current Time: " + LocalDateTime.now());
    }

    // This method runs every day at 9 AM
    @Scheduled(cron = "0 0 9 * * ?")
    public void runEveryMorning() {
        System.out.println(" Good morning! Running 9AM task.");
    }

    // This method runs 5 seconds after the previous execution finishes
    @Scheduled(fixedDelay = 5000)
    public void runWithFixedDelay() {
        System.out.println(" Fixed Delay Task: " + LocalDateTime.now());
    }
}