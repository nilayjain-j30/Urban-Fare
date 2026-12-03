package com.nilayjain.project.uber.Urban_Fare.repositories;

import com.nilayjain.project.uber.Urban_Fare.entities.Driver;
import com.nilayjain.project.uber.Urban_Fare.entities.Rating;
import com.nilayjain.project.uber.Urban_Fare.entities.Ride;
import com.nilayjain.project.uber.Urban_Fare.entities.Rider;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RatingRepository extends JpaRepository< Rating,Long > {
    List<Rating> findByRider(Rider rider);
    List<Rating> findByDriver(Driver driver);

   Optional<Rating> findByRide(Ride ride);
}
