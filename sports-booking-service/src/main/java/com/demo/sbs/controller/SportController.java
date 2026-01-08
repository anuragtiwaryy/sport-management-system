package com.demo.sbs.controller;

import com.demo.sbs.dto.ApiResponse;
import com.demo.sbs.service.SportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sports")
public class SportController {

    @Autowired
    private SportService sportService;

    @GetMapping("/sync")
    public ResponseEntity<?> syncSportsInDatabase() {

        sportService.syncSports();

        return ResponseEntity.ok(
                ApiResponse.success("Sports updated successfully", "Success"));
    }

    @GetMapping
    public ResponseEntity<?> fetchSports() {
        return ResponseEntity.ok(ApiResponse.success("Success", sportService.listSports()));
    }
}
