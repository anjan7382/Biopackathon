package com.eco.app.controller;

import com.eco.app.service.TrackingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;

@RestController
@CrossOrigin
public class TrackingController {

    @Autowired
    private TrackingService service;

    @GetMapping("/track/{id}")
    public void track(@PathVariable String id, HttpServletResponse response) throws IOException {
        response.sendRedirect("/index.html?pkg=" + id);
    }

    @PostMapping("/scan")
    public String save(@RequestParam String id, @RequestParam String city) {
        service.saveScan(id, city);
        return "saved";
    }

@GetMapping("/data/{id}")
public Map<String, Object> data(
        @PathVariable String id,
        @RequestParam(required = false) String city,
        @RequestParam(defaultValue = "1h") String filter) {

    if (city == null || city.isEmpty()) {
        city = "Unknown"; // better fallback
    }

    return service.getStats(id, city, filter);
    }
}
