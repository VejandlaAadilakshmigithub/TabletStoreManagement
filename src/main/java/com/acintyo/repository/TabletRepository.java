package com.acintyo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.acintyo.entity.Tablet;

public interface TabletRepository extends JpaRepository<Tablet,Long>{
	
	List<Tablet> findByName(String name);
	
	List<Tablet> findByBrand(String brand);

}
