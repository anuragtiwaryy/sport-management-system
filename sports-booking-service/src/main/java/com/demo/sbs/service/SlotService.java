package com.demo.sbs.service;

import com.demo.sbs.dto.SlotCreationRequest;
import com.demo.sbs.entity.Slot;

import java.util.List;

public interface SlotService {

    public Slot addSlot(Long venueId, SlotCreationRequest slotCreationRequest);

    List<Slot> findAvailableSlots();
}
