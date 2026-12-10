package org.example.coreandrest.controllers;

import org.example.coreandrest.models.Car;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class MainController {
    List<Car> cars = new ArrayList<>();

    public MainController() {
        cars.add(new Car(1,"Civic", "Honda", 130));
        cars.add(new Car(2,"Outlander XL", "Mitsubishi", 190));
        cars.add(new Car(3,"Jetta", "Volkswagen", 145));
        cars.add(new Car(4,"M2", "BMW", 340));
        cars.add(new Car(5,"E-Class", "Mercedes-Benz", 225));
    }

    @GetMapping("/cars")
    public ResponseEntity<List<Car>> getCars() {
        ResponseEntity<List<Car>> listResponseEntity = new ResponseEntity<>(cars, HttpStatus.OK);
        return listResponseEntity;
    }

    @GetMapping("/cars/{id}")
    public ResponseEntity<Car> getCarById(@PathVariable int id) {
        Optional<Car> car = cars.stream().filter(searchedCar -> searchedCar.getId() == id).findFirst();
        if (car.isPresent()) {
            return new ResponseEntity<>(car.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/cars")
    public ResponseEntity<Car> addCar (@RequestBody Car car) {
        cars.add(car);
        return new ResponseEntity<>(car, HttpStatus.CREATED);
    }

    @DeleteMapping("/cars/{id}")
    public ResponseEntity<Car> deleteCar(@PathVariable int id) {
        Optional<Car> optionalCar = cars.stream().filter(searchedCar -> searchedCar.getId() == id).findFirst();
        if (optionalCar.isPresent()) {
            cars.remove(optionalCar.get());
            return new ResponseEntity<>(optionalCar.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/cars/power/{power}")
    public ResponseEntity<List<Car>> getCarsByPowerHigherThan (@PathVariable int power) {
        List<Car> filteredCars = cars.stream().filter(searchedCar -> searchedCar.getPower() > power).toList();
        return new ResponseEntity<>(filteredCars, HttpStatus.OK);
    }

    @GetMapping("/cars/producer/{producer}")
    public ResponseEntity<List<Car>> getCarsByProducer (@PathVariable String producer) {
        List<Car> filteredCars = cars.stream().filter(searchedCar -> searchedCar.getProducer().equalsIgnoreCase(producer)).toList();
        return new ResponseEntity<>(filteredCars, HttpStatus.OK);
    }

}
