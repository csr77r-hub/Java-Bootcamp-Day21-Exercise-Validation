package com.example.exercisevalidation.Model;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Tracker {

    @NotEmpty(message = "id should be not empty.")
    @Size(min = 2, message = ("size should be more than 2."))
    private String id;

    @NotEmpty(message = "title should be not empty.")
    @Size(min = 8, message = "size should be more than 8.")
    private String title;

    @NotEmpty(message = "description should be not empty.")
    @Size(min = 15, message = "size should be more than 15 .")
    private String description;

    @NotNull(message = "status should be not empty.")
    @Pattern(regexp = "Not Started|in Progress|Completed", message = "Status must be Not Started or in Progress or Completed only")
    private String status;

    @NotEmpty(message = "company name should be not empty.")
    @Size(min = 6, message = "size should be more than 6.")
    private String companyName;
}
