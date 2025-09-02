package com.example.demo.cache;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.demo.entity.Whether;
import com.example.demo.repo.WhetherRespo;

import jakarta.annotation.PostConstruct;

@Component
public class WhetherCache {

	@Autowired
	WhetherRespo respo;

	Map<Integer, Whether> map = new HashMap<>();

	public void storeData(Whether w) {
		System.out.println("store data in cache");
		map.put(w.getCityId(), w);

	}

	@PostConstruct
	public void fetchAllDataFromDb() {
		List<Whether> list = respo.findAll();
System.out.println("fetch all data from db");
		for (Whether w : list) {
			map.put(w.getCityId(), w);
		}

	}

	public Whether getDataFromCache(int cityId) {

		System.out.println("get data from cache");
		return map.get(cityId);

	}

	public boolean checkData(int cityId) {
		return map.containsKey(cityId);

	}

	public void cleareCahce() {
		System.out.println("clear");
		map.clear();

	}

}
