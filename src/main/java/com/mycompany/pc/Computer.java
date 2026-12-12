
package com.mycompany.pc;

import java.util.ArrayList;

public class Computer implements Displayable {
    private String model;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean power;
    private ArrayList<Connectable> devices = new ArrayList<>();
    public Computer(){
        model = "null";
        cpu = new CPU();
        ram = new RAM();
        storage = new HDD();
        power = false;
    }

    public Computer(String model, CPU cpu, RAM ram, Storage storage) {
        this();
        this.model = model;
         if(ram!=null && cpu!=null && storage!=null){
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;}      
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public CPU getCpu() {
        return cpu;
    }

    public void setCpu(CPU cpu) {
        if (canUpgrade() && cpu != null) {
            this.cpu = cpu;
        }
    }

    public RAM getRam() {
        return ram;
    }

    public void setRam(RAM ram) {
        if (canUpgrade() && ram != null) {
            this.ram = ram;
        }
    }

    public Storage getStorage() {
        return storage;
    }

    public void setStorage(Storage storage) {
        if (canUpgrade() && storage != null) {
            this.storage = storage;
        }
    }

    public boolean canUpgrade() {
        if (power) {
            System.out.println("Turn off the computer before replacing hardware.");
            return false;
        }
        return true;
    }

    public boolean isPower() {
        return power;
    }

    
    public boolean PowerON(){
        if (power==true){
            System.out.println("PC Is Already ON");
            return false;
        }
        else
            power= true;
            return true;
    }
    
    public boolean PowerOFF(){
        if (power == true)
        {
        cpu.resetRegisters();
        power = false;
        return true;
        }
        else
        {
            System.out.println("PC Is Already OFF");
             return false;
        }
    }

    /**
     *
     * @return
     */
  @Override
    public String displaySpecs() {
      return "Computer--> Model: " + model
            + "\n" + cpu.displaySpecs()
            + "\n" + ram.displaySpecs()
            + "\n" + storage.displaySpecs() + "\n" + PowerStatus();
}


    public String PowerStatus() {
        if (power==true){
        return "Computer--> " + model + " is ON";
          }
        else
            return "Computer--> " + model + " is OFF";
    }
    
    
    
    
    
    
    
    
  
    
    public boolean connectDevice(Connectable device) {
        if (device != null && !devices.contains(device) && device.connect()) {
            devices.add(device);
            return true;
        }
        return false;
    }

    public boolean disconnectDevice(Connectable device) {
        if (devices.contains(device) && device.disconnect()) {
            devices.remove(device);
            return true;
        }
        return false;
    }

    public ArrayList<Connectable> getDevices() {
        return new ArrayList<>(devices);
    }

    public void displayDevices() {
        if (devices.isEmpty()) System.out.println("No Connected Devices.");
        for (Connectable device : devices) {
            System.out.println(device.getName());
        }
    }
}
