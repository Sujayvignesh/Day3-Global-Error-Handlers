package org.example.Day3_Global_Error_Handlers;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/resources")
public class ResourceController {

    @GetMapping("/{id}")
    public String getResource(@PathVariable Long id) {

        if (id != 1) {
            throw new ResourceNotFoundException(
                    "Resource not found with ID: " + id);
        }

        return "Resource found successfully!";
    }

    @GetMapping("/error")
    public String triggerError() {
        throw new RuntimeException("Test internal server error");
    }
}