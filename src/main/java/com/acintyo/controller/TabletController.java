package com.acintyo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.acintyo.entity.Tablet;
import com.acintyo.service.TabletService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;


@RestController
@RequestMapping("/tablets")
public class TabletController {
	
	private final TabletService tabSer;

	public TabletController(TabletService tabSer) {
		super();
		this.tabSer = tabSer;
	}
	
	@PostMapping
	public Tablet addTablet(@RequestBody Tablet tablet) {
		return tabSer.addTablet(tablet);
	}
	
	@GetMapping
	public List<Tablet> getAllTablets(){
		return tabSer.getAllTablets();
	}
	@GetMapping("/{id}")
	public Optional<Tablet> getTabletById(@PathVariable Long id) {
	    return tabSer.getTabletById(id);
	}

	@PatchMapping("/{id}")
	public Tablet updateTablet(@PathVariable Long id,@RequestBody Tablet tablet) {
		return tabSer.updateTablet(id, tablet);
	}
	
	@PutMapping("/{id}")
	public Tablet replaceTablet(@PathVariable Long id,@RequestBody Tablet tablet) {
		return tabSer.replaceTablet(id, tablet);
	}
	
	@GetMapping("/exists/{id}")
	public boolean existsTabletById(@PathVariable Long id) {
		return tabSer.existsTabletById(id);
		
	}
	
	@GetMapping("/search")
	public List<Tablet> getTabletsByName(@RequestParam String name) {
	    return tabSer.getTabletByName(name);
	}
	
	@GetMapping("/brand")
	public List<Tablet> getTabletsByBrand(@RequestParam String brand) {
	    return tabSer.getTabletsByBrand(brand);
	}
	
	
	@GetMapping("/page")
	public Page<Tablet> getAllTablets(
	        @RequestParam int page,
	        @RequestParam int size) {

	    Pageable pageable = PageRequest.of(page, size);

	    return tabSer.getAllTablets(pageable);
	}
}

// swager url for checking  http://localhost:8080/swagger-ui/index.html#/tablet-controller/getAllTablets_1




