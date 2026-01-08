package com.demo.sbs.controller;


import com.demo.sbs.dto.ApiResponse;
import com.demo.sbs.dto.SlotCreationRequest;
import com.demo.sbs.service.SlotService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/venues")
@RequiredArgsConstructor
public class SlotManagementController {

    private final SlotService slotService;

    @PostMapping("/{venueId}/slots")
    public ResponseEntity<?> createSlot(@PathVariable("venueId") Long venueId,@RequestBody SlotCreationRequest slotCreationRequest){
        slotService.addSlot(venueId,slotCreationRequest);
        return ResponseEntity.ok(ApiResponse.success("Slots Added Successfully",slotCreationRequest));
    }
}
