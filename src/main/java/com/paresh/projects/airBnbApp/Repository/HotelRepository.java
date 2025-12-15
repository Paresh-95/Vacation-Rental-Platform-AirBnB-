package com.paresh.projects.airBnbApp.Repository;

import com.paresh.projects.airBnbApp.Entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface HotelRepository extends JpaRepository<Hotel,Long> {
}
