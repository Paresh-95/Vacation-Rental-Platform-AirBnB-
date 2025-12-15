package com.paresh.projects.airBnbApp.Entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(
        uniqueConstraints = @UniqueConstraint(
            name = "unique_hotel_room_date",
            columnNames = {"hotelId","roomId","date"}
))
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //we should have unique for this for hotel_id room_id and date as we should have one inventory for one hotel's one room and one date

    @ManyToOne(fetch = FetchType.LAZY)   // when we fetch hotel do we need hotel info too if then keep it EAGER
    @JoinColumn(name = "hotel_id",nullable = false)
    private Hotel hotel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id",nullable = false)
    private Room room;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false,columnDefinition = "INTEGER DEFAULT 0")
    private Integer bookCount;

    @Column(nullable = false)
    private Integer totalCount;

    @Column(nullable = false, precision = 5,scale = 2)
    private BigDecimal surgeFactor;   //help to increase price of the room according to circumstances

    @Column(nullable = false, precision = 10,scale = 2)
    private BigDecimal price;   // base price * surgeFactor

    @Column(nullable = false)  //db is denormalized as per sql standards
    private String city;  //we have added city multiple times as we do not want join query for city as the joins are very slow


    @Column(nullable = false)
    private Boolean closed;


    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;


}
