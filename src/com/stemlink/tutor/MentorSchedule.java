package com.stemlink.tutor;

import java.util.ArrayList;
import java.util.List;

public class MentorSchedule {

    private List<String> availableSlots = new ArrayList<>();

    public void addSlot(String slot) {
        availableSlots.add(slot);
    }

    public List<String> getSlots() {
        return availableSlots;
    }

    // Validate if a slot is available
    public boolean isSlotAvailable(String slot) {
        return availableSlots.contains(slot);
    }

    // Static method to check slot conflict
    public static boolean hasConflict(String slot, List<String> takenSlots) {
        return takenSlots.contains(slot);
    }
}
