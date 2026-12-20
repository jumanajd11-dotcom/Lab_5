package com.example.lab5_q3.Controller;

import com.example.lab5_q3.Api.ApiResponse;
import com.example.lab5_q3.Model.Event;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v3/events")
public class EventController {

    //Create array
    ArrayList<Event> events = new ArrayList<>();

    //point 1:Display all event
    @GetMapping("/get-events")
    public ArrayList<Event> getEvents() {
        return events;
    }

    //point 2:Create new events
    @PostMapping("/add-events")
    public ApiResponse addEvents(@RequestBody Event event) {
        events.add(event);
        return new ApiResponse("Add event successfully");
    }

    //point 3:Update event
    @PutMapping("/update-events/{index}")
    public ApiResponse updateEvents(@PathVariable int index, @RequestBody Event event) {
        events.set(index, event);
        return new ApiResponse("Update event successfully");
    }

    //point 4:Delete event
    @DeleteMapping("/delete-events/{index}")
    public ApiResponse deleteEvents(@PathVariable int index) {
        events.remove(index);
        return new ApiResponse("Delete event successfully");
    }

    //point 5:Change capacity
    @PutMapping("/change-capacity/{index}/{capacity}")
    public ApiResponse changeCapacity(@PathVariable int index,@PathVariable int capacity) {
        Event event = events.get(index);
        event.setCapacity(capacity);
        return new ApiResponse("Capacity change successfully");
    }

    //point 6:Search event by given id
    @GetMapping("/search-events/{id}")
    public Event searchEvents(@PathVariable int id) {
        for (Event event : events) {
            if (event.getId() == id) {
                return event;
            }
        }
        return null;
    }
}
