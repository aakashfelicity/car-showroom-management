package com.showroom;

import com.showroom.model.Car;
import com.showroom.service.CarService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CarService service = new CarService();
        service.addCar(new Car("Tata Nexon", "Tata", 1200000));
        service.addCar(new Car("Hyundai Creta", "Hyundai", 15000000));

        System.out.println("Available Cars: ");
        for (Car car : service.getAllCars()) {
            System.out.println(car);
        }
    }
}