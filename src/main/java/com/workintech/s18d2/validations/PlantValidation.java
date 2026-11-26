package com.workintech.s18d2.validations;

import com.workintech.s18d2.entity.Fruit;
import com.workintech.s18d2.entity.Vegetable;
import com.workintech.s18d2.exceptions.PlantException;
import org.springframework.http.HttpStatus;

public final class PlantValidation {

    private PlantValidation() {
    }

    public static void checkId(long id) {
        if (id < 0) {
            throw new PlantException("Id cannot be less than zero: " + id, HttpStatus.BAD_REQUEST);
        }
    }

    public static void checkFruit(Fruit fruit) {
        if (fruit == null
                || fruit.getName() == null || fruit.getName().isBlank()
                || fruit.getPrice() == null || fruit.getPrice() < 0
                || fruit.getFruitType() == null) {
            throw new PlantException("Fruit fields (name, price, fruitType) must be provided and valid.", HttpStatus.BAD_REQUEST);
        }
    }

    public static void checkVegetable(Vegetable vegetable) {
        if (vegetable == null
                || vegetable.getName() == null || vegetable.getName().isBlank()
                || vegetable.getPrice() == null || vegetable.getPrice() < 0) {
            throw new PlantException("Vegetable fields (name, price) must be provided and valid.", HttpStatus.BAD_REQUEST);
        }
    }
}
