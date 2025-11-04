package com.akansha.projects.airBnbApp.repository;

import com.akansha.projects.airBnbApp.entity.Hotel;
import com.akansha.projects.airBnbApp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HotelRepository extends JpaRepository<Hotel, Long> {

    List<Hotel> findByOwner(User user);
}
