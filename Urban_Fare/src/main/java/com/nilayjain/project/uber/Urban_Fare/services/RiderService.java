package com.nilayjain.project.uber.Urban_Fare.services;

import com.nilayjain.project.uber.Urban_Fare.dto.DriverDto;
import com.nilayjain.project.uber.Urban_Fare.dto.RideDto;
import com.nilayjain.project.uber.Urban_Fare.dto.RideRequestDto;
import com.nilayjain.project.uber.Urban_Fare.dto.RiderDto;
import com.nilayjain.project.uber.Urban_Fare.entities.Rider;
import com.nilayjain.project.uber.Urban_Fare.entities.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

public interface RiderService  {
    // methods

    RideRequestDto requestRide(RideRequestDto rideRequestDto) ;
    RideDto cancelRide(Long rideId) ;
    DriverDto rateDriver(Long rideId, Integer rating);
    RiderDto getMyProfile();
    Page<RideDto> getAllMyRider(PageRequest pageRequest);
    Rider createNewRider(User user);
    Rider getCurrentRider();
}
