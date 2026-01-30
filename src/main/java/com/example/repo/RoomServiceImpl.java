package com.example.repo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Room;

@Service
public class RoomServiceImpl implements RoomService {

    @Autowired
private RoomRepository roomRepository;
    @Override
    public Room getRoomById(Long id) {
             return roomRepository.findById(id)
                .orElse(null);
    }
}
