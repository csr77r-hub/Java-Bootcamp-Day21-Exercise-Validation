package com.example.exercisevalidationq2.Controller;

import com.example.exercisevalidationq2.Api.ApiResponse;
import com.example.exercisevalidationq2.Model.Event;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v2/event")
public class EventController {

    ArrayList<Event> events = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?> getEvents() {
        return ResponseEntity.status(200).body(events);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addEvent(@RequestBody @Valid Event event, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        events.add(event);
        return ResponseEntity.status(200).body(new ApiResponse("Event added successfully."));
    }

    @PutMapping("/update/{index}")
    public ResponseEntity<?> updateEvent(@PathVariable int index, @RequestBody @Valid Event event, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        events.set(index, event);
        return ResponseEntity.status(200).body(new ApiResponse("Event update successfully."));
    }

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> deleteEvent(@PathVariable int index) {
        events.remove(index);
        return ResponseEntity.status(200).body(new ApiResponse("Event delete successfully."));
    }

    @PutMapping("/change/{index}/{capacity}")
    public ResponseEntity<?> changeCapacity(@PathVariable int index, @PathVariable int capacity) {
        for (int c = 0; c < events.size(); c++) {
            events.get(c).setCapacity(capacity);
            return ResponseEntity.status(200).body(new ApiResponse("Event change capacity successfully."));
        }
        return null;
    }

    @GetMapping("/search/{id}")
    public ResponseEntity<?> searchEvent(@PathVariable String id) {
        for (int e = 0; e < events.size(); e++) {
            events.get(e).getId();
            return ResponseEntity.status(200).body(events.get(e));
        }
        return null;
    }
}
