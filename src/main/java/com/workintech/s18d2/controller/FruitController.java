package com.workintech.s18d2.controller;

import com.workintech.s18d2.dto.PlantResult;
import com.workintech.s18d2.entity.Fruit;
import com.workintech.s18d2.services.FruitService;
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
@RequestMapping("/fruit")
public class FruitController {

    private final FruitService fruitService;

    public FruitController(FruitService fruitService) {
        this.fruitService = fruitService;
    }

    @GetMapping
    public ResponseEntity<List<Fruit>> listAscending() {
        return ResponseEntity.ok(fruitService.getByPriceAsc());
    }

    @GetMapping("/desc")
    public ResponseEntity<List<Fruit>> listDescending() {
        return ResponseEntity.ok(fruitService.getByPriceDesc());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlantResult<Fruit>> fetchSingle(@PathVariable("id") long id) {
        PlantValidation.checkId(id);
        Fruit found = fruitService.getById(id);
        return ResponseEntity.ok(new PlantResult<>("Fruit retrieved successfully", found));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<List<Fruit>> filterByName(@PathVariable("name") String name) {
        return ResponseEntity.ok(fruitService.searchByName(name));
    }

    @PostMapping("/{name}")
    public ResponseEntity<List<Fruit>> filterByNamePost(@PathVariable("name") String name) {
        return ResponseEntity.ok(fruitService.searchByName(name));
    }

    @PostMapping
    public ResponseEntity<Fruit> upsert(@RequestBody Fruit fruit) {
        PlantValidation.checkFruit(fruit);
        return ResponseEntity.ok(fruitService.save(fruit));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Fruit> removeById(@PathVariable("id") long id) {
        PlantValidation.checkId(id);
        return ResponseEntity.ok(fruitService.delete(id));
    }
}
