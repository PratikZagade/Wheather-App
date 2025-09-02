package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.cache.WhetherCache;
import com.example.demo.entity.Whether;
import com.example.demo.repo.WhetherRespo;

@Service
public class WHetherServiceImpl implements WHetherService {

	@Autowired
	WhetherRespo whetherRespo;

	@Autowired
	WhetherCache cache;

	@Override
	public void saveWhetherDetails(Whether w) {

		whetherRespo.save(w);
	}

	@Override
	public Whether getWhetherDetails(int id) {

		if (cache.checkData(id)) {
			return cache.getDataFromCache(id);
		}

		System.out.println("get data from db");
		Whether w = whetherRespo.findById(id).get();
		cache.storeData(w);

		return w;
	}

}
