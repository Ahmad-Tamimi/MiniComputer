
package com.mycompany.pc;

public class CPU implements Displayable {
    private String model;
    private int cores;
    private double clockSpeed;
    private int accumulator;
    private int programCounter;
    public CPU() {
        model="model";
        cores =1;
        clockSpeed = 1;
        accumulator = 0;
        programCounter=0;
    }

    public CPU(String model, int cores, double clockSpeed, int accumulator, int programCounter) {
        this();
        this.model = model;
        if(cores>0 && clockSpeed >0 && programCounter>=0){
        this.cores = cores;
        this.clockSpeed = clockSpeed;
        this.accumulator = accumulator;
        this.programCounter = programCounter;}
    }
 

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getCores() {
        return cores;
    }

    public void setCores(int cores) {
    if (cores > 0) {
        this.cores = cores;
    }
}

    public double getClockSpeed() {
        return clockSpeed;
    }

    public void setClockSpeed(double clockSpeed) {
    if (clockSpeed > 0) {
        this.clockSpeed = clockSpeed;
    }
}

    public int getAccumulator() {
        return accumulator;
    }

    public void setAccumulator(int accumulator) {
        this.accumulator = accumulator;
    }

    public int getProgramCounter() {
        return programCounter;
    }

    public void setProgramCounter(int programCounter) {
    if (programCounter >= 0) {
        this.programCounter = programCounter;
    }
}

    @Override
    public String displaySpecs() {
        return "CPU--> " + "model: " + model + ", cores: " + cores + ", clockSpeed: " + clockSpeed + ", accumulator: " + accumulator + ", programCounter: " + programCounter;
    }
    
    public void resetRegisters() {
        accumulator = 0;
        programCounter = 0;
    }
    
    
}
