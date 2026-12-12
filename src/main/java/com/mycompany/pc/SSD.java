package com.mycompany.pc;

public class SSD extends Storage {
    public SSD() { super(); }
    public SSD(String deviceName, int totalCapacity, double usedCapacity) {
        super(deviceName, totalCapacity, usedCapacity);
    }

    @Override
    public boolean readData(Data data) {
        if (data == null || !getStoreddata().contains(data)) {
            System.out.println("Data Not Found.");
            return false;
        }
        System.out.println("SSD reading " + data.getName() + " at 550 MB/s (simulated)");
        return true;
    }

    @Override
    public boolean writeData(Data data) {
        if (StoreData(data)) {
            System.out.println("SSD writing " + data.getName() + " at 500 MB/s (simulated)");
            return true;
        }
        return false;
    }

    @Override
    public String displaySpecs() {
        return "SSD | " + super.displaySpecs() + " | Read: 550 MB/s, Write: 500 MB/s";
    }
}
