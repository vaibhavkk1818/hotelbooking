package com.example;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.entity.Room;
import com.entity.Gallery;
import com.entity.User;
import com.example.repo.RoomRepository;
import com.example.repo.GalleryRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class PageController {

    @Autowired
    private RoomRepository roomRepo;

    @Autowired
    private GalleryRepository galleryRepo;

    /* ---------- USER FOR NAVBAR ---------- */
    @ModelAttribute
    public void addUserToModel(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user != null) {
            model.addAttribute("username", user.getName());
        }
    }

    /* ---------- INDEX ---------- */
    @GetMapping({"/", "/index"})
    public String index() {
        return "index";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/amenities")
    public String amenities(Model model) {
        List<Map<String, String>> amenities = List.of(
            Map.of(
                "title", "Infinity Pool & Sun Deck",
                "description", "Relax at our rooftop infinity pool and sun deck.",
                "image", "assets/img/hotel/amenities-1.webp"
            ),
            Map.of(
                "title", "Luxury Spa & Wellness",
                "description", "Indulge in rejuvenating spa treatments.",
                "image", "assets/img/hotel/amenities-2.webp"
            )
        );

        model.addAttribute("amenities", amenities);
        return "amenities";
    }

    @GetMapping("/booking")
    public String booking(@RequestParam(name="roomId", required=false) Long roomId, Model model) {
        if (roomId != null) {
            Room room = roomRepo.findById(roomId)
                    .orElseThrow(() -> new RuntimeException("Room not found"));
            model.addAttribute("selectedRoom", room);
        }
        return "booking";
    }


    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }

    @GetMapping("/events")
    public String events() {
        return "events";
    }

    @GetMapping("/gallery")
    public String gallery(Model model) {
        model.addAttribute("galleryList", galleryRepo.findAll());
        return "gallery";
    }

    @GetMapping("/location")
    public String location() {
        return "location";
    }

    @GetMapping("/offers")
    public String offers() {
        return "offers";
    }

    @GetMapping("/privacy")
    public String privacy() {
        return "privacy";
    }

    @GetMapping("/restaurant")
    public String restaurant() {
        return "restaurant";
    }

    /* ---------- ROOMS (OPEN FOR ALL) ---------- */
    @GetMapping("/rooms")
    public String rooms(Model model) {
        model.addAttribute("rooms", roomRepo.findAll());
        return "rooms";
    }

    /* ---------- ROOM DETAILS (LOGIN REQUIRED) ---------- */
    @GetMapping("/room/{id}")
    public String roomDetails(@PathVariable Long id,
                              HttpSession session,
                              Model model) {

        User user = (User) session.getAttribute("loggedInUser");

        // 🔐 Guest → login first
        if (user == null) {
            session.setAttribute("redirectAfterLogin", "/room/" + id);
            return "redirect:/login";
        }

        Room room = roomRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        model.addAttribute("room", room);
        return "room-details";
    }

    @GetMapping("/starter-page")
    public String starterPage() {
        return "starter-page";
    }

    @GetMapping("/404")
    public String error404() {
        return "404";
    }
}
