package com.paresh.projects.airBnbApp.Entity;

import com.paresh.projects.airBnbApp.Entity.Enum.Gender;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Setter
@Getter
@Entity
public class Guest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne()
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private Integer age;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String phoneNo;

//    @ManyToMany(mappedBy = "guests")
//    private Set<Booking> bookings;

}
