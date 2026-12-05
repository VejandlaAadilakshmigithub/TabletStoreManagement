package com.acintyo.service;

import java.util.List;
import java.util.Optional;

import com.acintyo.entity.Tablet;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TabletService {
	Tablet addTablet(Tablet tablet);
	
	List<Tablet> getAllTablets();

	Optional<Tablet> getTabletById(Long id);
	
	Tablet updateTablet(Long id,Tablet tablet);
	
	Tablet replaceTablet(Long id,Tablet tablet);
	
	boolean existsTabletById(Long id);
	
	List<Tablet> getTabletByName(String name);

	List<Tablet> getTabletsByBrand(String brand);
	
	Page<Tablet> getAllTablets(Pageable pageable);
	
}
