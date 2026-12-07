
package com.acintyo.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.acintyo.entity.Tablet;
import com.acintyo.repository.TabletRepository;
import com.acintyo.exception.TabletNotFoundException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class TabletServiceImpl implements TabletService {

    private final TabletRepository tabletRepository;

    private static final Logger logger =
            LoggerFactory.getLogger(TabletServiceImpl.class);

    public TabletServiceImpl(TabletRepository tabletRepository) {
        this.tabletRepository = tabletRepository;
    }

    @Override
    public Tablet addTablet(Tablet tablet) {

        Tablet savedTablet = tabletRepository.save(tablet);

        // INFO: Tablet added successfully
        logger.info("Tablet added successfully with ID: {}", savedTablet.getId());

        return savedTablet;
    }

    @Override
    public List<Tablet> getAllTablets() {
        return tabletRepository.findAll();
    }

    @Override
    public Tablet getTabletById(Long id) {

        // DEBUG: Searching tablet
        logger.debug("Searching tablet with ID: {}", id);

        try {
            return tabletRepository.findById(id)
                    .orElseThrow(() ->
                            new TabletNotFoundException(
                                    "Tablet not found with ID: " + id
                            ));

        } catch (TabletNotFoundException ex) {

            logger.warn("Tablet not found with ID: {}", id);

            throw ex;
        }
    }

    @Override
    public Tablet updateTablet(Long id, Tablet tablet) {

        Tablet existingTablet = tabletRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tablet not found"));

        if (tablet.getName() != null) {
            existingTablet.setName(tablet.getName());
        }

        if (tablet.getBrand() != null) {
            existingTablet.setBrand(tablet.getBrand());
        }

        if (tablet.getPrice() > 0) {
            existingTablet.setPrice(tablet.getPrice());
        }

        if (tablet.getQuantity() > 0) {
            existingTablet.setQuantity(tablet.getQuantity());
        }

        return tabletRepository.save(existingTablet);
    }

    @Override
    public Tablet replaceTablet(Long id, Tablet tablet) {

        Tablet existingTablet = tabletRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tablet not found"));

        existingTablet.setName(tablet.getName());
        existingTablet.setBrand(tablet.getBrand());
        existingTablet.setPrice(tablet.getPrice());
        existingTablet.setQuantity(tablet.getQuantity());

        return tabletRepository.save(existingTablet);
    }

    public void deleteTablet(Long id) {

        Tablet existTabl = tabletRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tablet not found"));

        tabletRepository.delete(existTabl);
    }

    @Override
    public boolean existsTabletById(Long id) {
        return tabletRepository.existsById(id);
    }

    @Override
    public List<Tablet> getTabletByName(String name) {
        return tabletRepository.findByName(name);
    }

    @Override
    public List<Tablet> getTabletsByBrand(String brand) {
        return tabletRepository.findByBrand(brand);
    }

    @Override
    public Page<Tablet> getAllTablets(Pageable pageable) {
        return tabletRepository.findAll(pageable);
    }
}
