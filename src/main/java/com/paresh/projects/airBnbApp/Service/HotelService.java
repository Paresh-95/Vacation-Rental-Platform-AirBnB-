package com.paresh.projects.airBnbApp.Service;


import com.paresh.projects.airBnbApp.Dto.HotelDto;

public interface HotelService {

    HotelDto createNewHotel( HotelDto hotelDto);

    HotelDto getHotelById(Long hotelId);

    HotelDto updateHotelById(Long hotelId, HotelDto hotelDto);

    void deleteHotelById(Long hotelId);

    void activateHotel(Long hotelId);
}

