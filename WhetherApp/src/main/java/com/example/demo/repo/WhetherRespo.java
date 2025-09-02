package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Whether;

public interface WhetherRespo extends JpaRepository<Whether, Integer>{

}
