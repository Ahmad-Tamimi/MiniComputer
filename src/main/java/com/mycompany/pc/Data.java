package com.mycompany.pc;

public class Data implements Displayable {
    private double space;
    private String name;
    public Data(){
        this.space=0;
    }

    public Data(String name, double space) {
        if(space>=0){
        this.space = space;}
        this.name = name;
    }

    public double getSpace() {
        return space;
    }

    public void setSpace(double space) {
    if (space >= 0) {
        this.space = space;
    }
}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String displaySpecs() {
        return "Data{" + "File Name: " + name + ", Space: " + space + "Gb" +  '}';
    }
    
    
  
    
}
