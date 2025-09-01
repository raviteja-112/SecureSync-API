package com.example.demo.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ScheduleTask {

	@Scheduled(fixedRate = 5000)
	public void handleSchedule() {
		System.out.println("Priting from scheduler.");
	}

}
