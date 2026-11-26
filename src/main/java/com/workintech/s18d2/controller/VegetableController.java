package com.workintech.s18d2.controller;

import com.workintech.s18d2.dto.PlantResult;
import com.workintech.s18d2.entity.Vegetable;
import com.workintech.s18d2.services.VegetableService;
import com.workintech.s18d2.validations.PlantValidation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/vegetable")
public class VegetableController {

    private final VegetableService vegetableService;

    public VegetableController(VegetableService vegetableService) {
        this.vegetableService = vegetableService;
    }

    @GetMapping
    public ResponseEntity<List<Vegetable>> listAscending() {
        return ResponseEntity.ok(vegetableService.getByPriceAsc());
    }

    @GetMapping("/desc")
    public ResponseEntity<List<Vegetable>> listDescending() {
        return ResponseEntity.ok(vegetableService.getByPriceDesc());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlantResult<Vegetable>> fetchSingle(@PathVariable("id") long id) {
        PlantValidation.checkId(id);
        Vegetable found = vegetableService.getById(id);
        return ResponseEntity.ok(new PlantResult<>("Vegetable retrieved successfully", found));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<List<Vegetable>> filterByName(@PathVariable("name") String name) {
        return ResponseEntity.ok(vegetableService.searchByName(name));
    }

    @PostMapping("/{name}")
    public ResponseEntity<List<Vegetable>> filterByNamePost(@PathVariable("name") String name) {
        return ResponseEntity.ok(vegetableService.searchByName(name));
    }

    @PostMapping
    public ResponseEntity<Vegetable> upsert(@RequestBody Vegetable vegetable) {
        PlantValidation.checkVegetable(vegetable);
        return ResponseEntity.ok(vegetableService.save(vegetable));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Vegetable> removeById(@PathVariable("id") long id) {
        PlantValidation.checkId(id);
        return ResponseEntity.ok(vegetableService.delete(id));
    }
}
