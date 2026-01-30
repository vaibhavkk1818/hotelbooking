package com.example.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.entity.Room;
@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
}