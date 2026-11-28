package com.pm.learnsecurity.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rooms")
public class RoomController {
    @PostMapping
    public String addRoom (){
        return "Room added";
    }

    @GetMapping("/{id}")
    public String getRoomByID(@PathVariable String id){
        return "Room fetched for id : " + id;
    }

    @GetMapping
    public String getAllRooms(){
        return "All rooms fetched";
    }
}
