package com.showroom;

import com.showroom.model.Car;
import com.showroom.service.CarService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CarServiceTest {

    @Test
    public void testAddCar() {
        CarService service = new CarService();
        Car car = new Car("Nexon", "Tata", 12000000);
        service.addCar(car);
        Assertions.assertEquals(1, service.getAllCars().size());
    }
}
