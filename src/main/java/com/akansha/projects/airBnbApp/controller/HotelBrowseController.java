package com.akansha.projects.airBnbApp.controller;

import com.akansha.projects.airBnbApp.dto.HotelDto;
import com.akansha.projects.airBnbApp.dto.HotelInfoDto;
import com.akansha.projects.airBnbApp.dto.request.HotelSearchRequest;
import com.akansha.projects.airBnbApp.service.HotelService;
import com.akansha.projects.airBnbApp.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
public class HotelBrowseController {

    private final InventoryService inventoryService;
    private final HotelService hotelService;

    @GetMapping("/search")
    public ResponseEntity<Page<HotelDto>> searchHotels(@RequestBody HotelSearchRequest hotelSearchRequest){
        Page<HotelDto> page =  inventoryService.searchHotels(hotelSearchRequest);

        return new ResponseEntity<>(page, HttpStatus.OK);
    }

    @GetMapping("/{hotelId}/info")
    public ResponseEntity<HotelInfoDto> searchHotels(@PathVariable ("hotelId") Long hotelId){
        HotelInfoDto response =  hotelService.getHotelInfoById(hotelId);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
