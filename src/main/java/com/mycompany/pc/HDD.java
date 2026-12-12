package com.mycompany.pc;

public class HDD extends Storage {
    public HDD() { super(); }
    public HDD(String deviceName, int totalCapacity, double usedCapacity) {
        super(deviceName, totalCapacity, usedCapacity);
    }

    @Override
    public boolean readData(Data data) {
        if (data == null || !getStoreddata().contains(data)) {
            System.out.println("Data Not Found.");
            return false;
        }
        System.out.println("HDD reading " + data.getName() + " at 150 MB/s (simulated)");
        return true;
    }

    @Override
    public boolean writeData(Data data) {
        if (StoreData(data)) {
            System.out.println("HDD writing " + data.getName() + " at 120 MB/s (simulated)");
            return true;
        }
        return false;
    }

    @Override
    public String displaySpecs() {
        return "HDD | " + super.displaySpecs() + " | Read: 150 MB/s, Write: 120 MB/s";
    }
}
