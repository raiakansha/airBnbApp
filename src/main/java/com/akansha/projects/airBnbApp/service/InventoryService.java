package com.akansha.projects.airBnbApp.service;


import com.akansha.projects.airBnbApp.dto.HotelDto;
import com.akansha.projects.airBnbApp.dto.InventoryDto;
import com.akansha.projects.airBnbApp.dto.request.HotelSearchRequest;
import com.akansha.projects.airBnbApp.dto.request.UpdateInventoryRequestDto;
import com.akansha.projects.airBnbApp.entity.Room;
import org.springframework.data.domain.Page;

import java.util.List;

public interface InventoryService {

    void initializeRoomForAYear(Room room);

    void deleteAllInventories(Room room);

    Page<HotelDto> searchHotels(HotelSearchRequest hotelSearchRequest);

    List<InventoryDto> getAllInventories(Long roomId);

    void updateInventory(Long roomId, UpdateInventoryRequestDto updateInventoryRequestDto);
}
