package com.parking.parkinglot.ejb;

import com.parking.parkinglot.common.CarDto;
import com.parking.parkinglot.entities.Car;
import com.parking.parkinglot.servlets.Cars;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@Stateless
public class CarsBean {

    private static final Logger LOG = Logger.getLogger(CarsBean.class.getName());

    @PersistenceContext
    EntityManager entityManager;

    public List<CarDto> copyCarsToDto(List<Car> inputList){

        List<CarDto> carsDtoList_Converted = new ArrayList<>();

        for(int i = 0; i < inputList.size(); i++){

            // object parameters
            Long id = inputList.get(i).getId();
            String licensePlate = inputList.get(i).getLicensePlate();
            String parkingSpot = inputList.get(i).getParkingSpot();
            String ownerName = inputList.get(i).getOwner().getUsername();

            CarDto carDtoObject = new CarDto(id, licensePlate, parkingSpot, ownerName);

            carsDtoList_Converted.add(carDtoObject);

        }

        return carsDtoList_Converted;
    }

    public List<CarDto> findAllCars(){

        try {
            LOG.info("findAllCars");

            TypedQuery<Car> typedQuery = entityManager.createQuery("SELECT c FROM Car c", Car.class);
            List<Car> cars = typedQuery.getResultList();

            return copyCarsToDto(cars);
        }
        catch (Exception e){
            throw new EJBException(e);
        }

    }

}
