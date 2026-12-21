package com.example.exercisevalidationq2.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Event {

    @NotEmpty(message = "Id should be not empty.")
    @Size(min = 2, message = "size should be more than 2.")
    private String id;

    @NotEmpty(message = "Description should be not empty.")
    @Size(min = 15, message = "size should be more than 15 .")
    private String description;

    @NotNull(message = "Capacity should be not empty.")
    @Positive(message = "Capacity should be positive number.")
    @Min(25)
    private int capacity;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "Start date should be not empty.")
    @FutureOrPresent(message = "Start date should be today or future.")
    private LocalDate startDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "End date should be not empty.")
    @Future(message = "End date should be future.")
    private LocalDate endDate;

}
