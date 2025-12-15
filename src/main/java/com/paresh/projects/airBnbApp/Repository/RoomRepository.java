package com.paresh.projects.airBnbApp.Repository;

import com.paresh.projects.airBnbApp.Entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room,Long> {
}
