package com.paresh.projects.airBnbApp.Service.impl;

import com.paresh.projects.airBnbApp.Dto.RoomDto;

import com.paresh.projects.airBnbApp.Entity.Hotel;
import com.paresh.projects.airBnbApp.Entity.Room;
import com.paresh.projects.airBnbApp.Exception.ResourceNotFound;
import com.paresh.projects.airBnbApp.Repository.HotelRepository;
import com.paresh.projects.airBnbApp.Repository.RoomRepository;
import com.paresh.projects.airBnbApp.Service.RoomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {

    private final HotelRepository hotelRepository;
    private final RoomRepository roomRepository;
    private final ModelMapper modelMapper;


    @Override
    public RoomDto createNewRoom(Long hotelId,RoomDto roomDto) {
        log.info("Creating new room in hotel with Id: {}",hotelId);
        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(()-> new ResourceNotFound("Hotel Not Found with ID: "+hotelId));
        Room room = modelMapper.map(roomDto, Room.class);
        room.setHotel(hotel);
        room = roomRepository.save(room);
//        TODO: Create Inventroy as soon as room is created and hotel is active
        return modelMapper.map(room,RoomDto.class);

    }

    @Override
    public List<RoomDto> getAllRoomInHotel(Long hotelId) {
        log.info("Getting all rooms hotel with Id: {}",hotelId);
        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(()-> new ResourceNotFound("Hotel Not Found with ID: "+hotelId));
       return hotel.getRooms()
               .stream()
               .map((room) -> modelMapper.map(room, RoomDto.class))
               .toList();
    }

    @Override
    public RoomDto getRoomById(Long roomId) {
        log.info("Getting the rooms with id : {}",roomId);
        Room room = roomRepository
                .findById(roomId)
                .orElseThrow(()-> new ResourceNotFound("Room Not Found with ID"+roomId));
        return modelMapper.map(room,RoomDto.class);
    }



    @Override
    public void deleteRoomById(Long roomId) {
        log.info("Deleting the rooms with id : {}",roomId);
        Room room = roomRepository
                .findById(roomId)
                .orElseThrow(()-> new ResourceNotFound("Room Not Found with ID"+roomId));
        roomRepository.deleteById(roomId);

//        TODO delete all future inventory for this room
    }
}
