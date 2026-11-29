package com.cse213project.bookfair.Erin.model;

import java.io.Serializable;

public class StaffShift implements Serializable {
    private String staffName;
    private String zone;
    private String shiftTime;

    public StaffShift(String staffName, String zone, String shiftTime) {
        this.staffName = staffName;
        this.zone = zone;
        this.shiftTime = shiftTime;
    }

    public String getStaffName() { return staffName; }
    public String getZone() { return zone; }
    public String getShiftTime() { return shiftTime; }
}