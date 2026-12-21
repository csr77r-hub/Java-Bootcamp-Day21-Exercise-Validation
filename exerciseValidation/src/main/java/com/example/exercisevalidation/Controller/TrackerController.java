package com.example.exercisevalidation.Controller;

import com.example.exercisevalidation.Api.ApiResponse;
import com.example.exercisevalidation.Model.Tracker;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v2/tracker")
public class TrackerController {

    ArrayList<Tracker> trackers = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?> getTrackers() {
        return ResponseEntity.status(200).body(trackers);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addTracker(@RequestBody @Valid Tracker tracker, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        trackers.add(tracker);
        return ResponseEntity.status(200).body(new ApiResponse("Tracker added successfully."));
    }

    @PutMapping("/update/{index}")
    public ResponseEntity<?> updateTracker(@PathVariable int index, @RequestBody @Valid Tracker tracker, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        trackers.set(index, tracker);
        return ResponseEntity.status(200).body(new ApiResponse("Tracker update successfully."));
    }

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> deleteTracker(@PathVariable int index) {
        trackers.remove(index);
        return ResponseEntity.status(200).body(new ApiResponse("Tracker delete successfully."));
    }

    @PutMapping("/change/{index}")
    public ResponseEntity<?> changeStatus(@PathVariable int index) {
        if (trackers.get(index).getStatus().equals("Not Started")) {
            trackers.get(index).setStatus("in Progress");
        } else if (trackers.get(index).getStatus().equals("in Progress")) {
            trackers.get(index).setStatus("Completed");
        }
        return ResponseEntity.status(200).body(new ApiResponse("Change status is successfully."));
    }

    @GetMapping("search/{title}")
    public ResponseEntity<?> searchTitle(@PathVariable String title) {
        for (int t = 0; t < trackers.size(); t++) {
            if (trackers.get(t).getTitle().equalsIgnoreCase(title)) {
                return ResponseEntity.status(200).body((trackers.get(t)));
            }
        }
        return null;
    }

    @GetMapping("/company/{companyName}")
    public ResponseEntity<?> AllProjectCompany(@PathVariable String companyName) {
        ArrayList<Tracker> trackers1 = new ArrayList<>();
        for (Tracker t : trackers) {
            if (t.getCompanyName().equalsIgnoreCase(companyName)) {
                trackers1.add(t);
            }
        }
        return ResponseEntity.status(200).body((trackers1));
    }
}
