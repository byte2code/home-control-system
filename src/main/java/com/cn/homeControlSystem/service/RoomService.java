package com.cn.homeControlSystem.service;

import com.cn.homeControlSystem.model.Room;
import com.cn.homeControlSystem.repositories.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RoomService {

    @Autowired
    private RoomRepository roomRepo;

    public List<Room> getAllRooms() {
        return roomRepo.findAll();
    }

    public Room getRoomById(int id) {
        return roomRepo.findById(id).orElse(null);
    }

    public void addRoom(Room room) {
         roomRepo.save(room);
    }

    public void deleteRoom(int id) {
        Room room = getRoomById(id);
        roomRepo.delete(room);
    }
}
