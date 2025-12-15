package com.paresh.projects.airBnbApp.Service;


import com.paresh.projects.airBnbApp.Dto.HotelDto;
import com.paresh.projects.airBnbApp.Dto.RoomDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface RoomService {
    RoomDto createNewRoom(Long hotelId,RoomDto roomDto);

    List<RoomDto> getAllRoomInHotel(Long hotelId);

    RoomDto getRoomById(Long roomId);

    void deleteRoomById(Long roomId);

}
