package com.paresh.projects.airBnbApp.Service.impl;

import com.paresh.projects.airBnbApp.Dto.HotelDto;
import com.paresh.projects.airBnbApp.Entity.Hotel;
import com.paresh.projects.airBnbApp.Exception.ResourceNotFound;
import com.paresh.projects.airBnbApp.Repository.HotelRepository;
import com.paresh.projects.airBnbApp.Service.HotelService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;



@Service
@Slf4j
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService {

    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;


    @Override
    public HotelDto createNewHotel(HotelDto hotelDto) {
        log.info("Creating new Hotel with name {}",hotelDto.getName());
        Hotel hotel = modelMapper.map(hotelDto,Hotel.class);
        hotel.setActive(false);
        hotel = hotelRepository.save(hotel);
        log.info("Creating new a Hotel with id {}",hotelDto.getId());
        return modelMapper.map(hotel,HotelDto.class);

    }

    @Override
    public HotelDto getHotelById(Long hotelId) {
        log.info("Getting new Hotel with id {}", hotelId);

        Hotel hotel = hotelRepository
                    .findById(hotelId)
                    .orElseThrow(()-> new ResourceNotFound("Hotel Not Found with ID: "+hotelId));
        return modelMapper.map(hotel,HotelDto.class);
    }

    @Override
    public HotelDto updateHotelById(Long hotelId, HotelDto hotelDto) {
        log.info("Updating new Hotel with id {}", hotelId);

        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(()-> new ResourceNotFound("Hotel Not Found with ID: "+hotelId));
        modelMapper.map(hotelDto,hotel);
        hotel.setId(hotelId);
        hotel = hotelRepository.save(hotel);
        return modelMapper.map(hotel,HotelDto.class);

    }

    @Override
    public void deleteHotelById(Long hotelId) {
        log.info("Deleting a Hotel with id {}", hotelId);
         boolean exists = hotelRepository.existsById(hotelId);
         if(!exists) throw new ResourceNotFound("Hotel Not Found with ID: "+hotelId);
         hotelRepository.deleteById(hotelId);
         //delete the inventries for the hotel
    }

    @Override
    public void activateHotel(Long hotelId) {
        log.info("Activating new Hotel with id {}", hotelId);
        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(()-> new ResourceNotFound("Hotel Not Found with ID: "+hotelId));
        hotel.setActive(true);
//        TODO: Create Inventory for all the rooms for the hotel

    }


}
