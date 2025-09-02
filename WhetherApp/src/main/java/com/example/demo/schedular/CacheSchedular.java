package com.example.demo.schedular;

import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.demo.cache.WhetherCache;
import com.example.demo.entity.Whether;

@EnableScheduling
@Component
public class CacheSchedular {

	@Autowired
	WhetherCache whetherCache;
	
	
	@Scheduled(fixedDelay = 20,initialDelay = 20,  timeUnit = TimeUnit.SECONDS)
	public void run()
	{
		whetherCache.cleareCahce();
		whetherCache.fetchAllDataFromDb();
		
		
		
		
	}
	
	
	
}
