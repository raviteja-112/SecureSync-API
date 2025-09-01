package com.example.demo.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class AsyncService {
    @Async("csvTaskExecutor")
    public void asyncMethod() {
       System.out.println(Thread.currentThread().getName());
    }
	
}
