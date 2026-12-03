package com.nilayjain.project.uber.Urban_Fare.repositories;

import com.nilayjain.project.uber.Urban_Fare.entities.Payment;
import com.nilayjain.project.uber.Urban_Fare.entities.Ride;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long > {
    Optional<Payment> findByRide(Ride ride);
}
