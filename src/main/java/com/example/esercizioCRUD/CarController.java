package com.example.esercizioCRUD;

import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


    @RestController
    @RequestMapping("/cars")
    public class CarController {

        @Autowired
        private CarRepository carRepository;

        @PostMapping
        public Car createCar(@RequestBody Car car) {
            return carRepository.save(car);
        }

        @GetMapping
        public List<Car> getAllCars() {
            return carRepository.findAll();
        }
        @GetMapping("/search")
        public Page<Car> searchCars(@RequestParam String modelName, Pageable pageable) {
            return carRepository.findByModelNameContaining(modelName, pageable);
        }

        @GetMapping("/{id}")
        public ResponseEntity<Car> getSingleCar(@PathVariable Long id) {
            if (carRepository.existsById(id)) {
                Car car = carRepository.findById(id).get();
                return ResponseEntity.ok(car);
            } else {
                return ResponseEntity.notFound().build();
            }
        }

        @PatchMapping("/{id}")
        public ResponseEntity<Car> updateType(@PathVariable Long id, @RequestParam CarType type) {
            if (!carRepository.existsById(id)) {
                return ResponseEntity.notFound().build();
            }

            Car car = carRepository.findById(id).get();
            car.setType(type);
            Car updatedCar = carRepository.save(car);

            return ResponseEntity.ok(updatedCar);
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteCar(@PathVariable Long id) {
            if (carRepository.existsById(id)) {
                carRepository.deleteById(id);
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        }

        @DeleteMapping
        public void deleteAllCars() {
            carRepository.deleteAll();
        }
    }

