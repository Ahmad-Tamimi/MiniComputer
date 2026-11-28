
package com.mycompany.pc;

public class Computer implements Displayable {
    private String model;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean power;
    public Computer(){
        model = "null";
        cpu = new CPU();
        ram = new RAM();
        storage = new Storage();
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
        if(cpu!=null){
        this.cpu = cpu;}
    }

    public RAM getRam() {
        return ram;
    }

    public void setRam(RAM ram) {
         if(ram!=null){
        this.ram = ram;}
    }

    public Storage getStorage() {
        return storage;
    }

    public void setStorage(Storage storage) {
         if(storage!=null){
        this.storage = storage;}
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
            + "\n" + storage.displaySpecs();
}


    public String PowerStatus() {
        if (power==true){
        return "Computer--> " + model + " is ON";
          }
        else
            return "Computer--> " + model + " is OFF";
    }
    
    
    
    
    
    
    
    
  
    
}
