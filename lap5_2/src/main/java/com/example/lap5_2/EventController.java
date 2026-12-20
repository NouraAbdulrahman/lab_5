package com.example.lap5_2;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/events")

public class EventController {
    ArrayList<Event> events = new ArrayList<>();

    @PostMapping("/add")
    public String addEvent(@RequestBody Event event) {

        for (Event e : events) {
            if (e.getID().equals(event.getID())) {
                return "Event already exists";
            }
        }

        events.add(event);
        return "Event added successfully";
    }

    @GetMapping("/get")
    public ArrayList<Event> getEvents() {
        return events;
    }

    @PutMapping("/update/{ID}")
    public String updateEvent(@PathVariable String ID, @RequestBody Event event) {

        for (Event e : events) {

            if (e.getID().equals(ID)) {

                e.setDescription(event.getDescription());
                e.setCapacity(event.getCapacity());
                e.setStartDate(event.getStartDate());
                e.setEndDate(event.getEndDate());

                return "Event updated successfully";
            }
        }

        return "Event not found";
    }
    @DeleteMapping("/delete/{ID}")
    public String deleteEvent(@PathVariable String ID) {

        for (int i = 0; i < events.size(); i++) {

            if (events.get(i).getID().equals(ID)) {

                events.remove(i);
                return "Event deleted successfully";
            }
        }

        return "Event not found";
    }

    @PutMapping("/capacity/{ID}/{capacity}")
    public String changeCapacity(@PathVariable String ID, @PathVariable("capacity") int capacity) {

        if (capacity < 0) {
            return "Capacity cannot be negative";
        }

        for (Event e : events) {

            if (e.getID().equals(ID)) {

                e.setCapacity(capacity);

                return "Capacity updated successfully";
            }
        }

        return "Event not found";
    }



    @GetMapping("/search/{ID}")
    public Object searchEvent(@PathVariable String ID) {

        for (Event e : events) {

            if (e.getID().equals(ID)) {
                return e;
            }
        }

        return "Event not found";
    }
}
