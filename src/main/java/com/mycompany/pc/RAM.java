
package com.mycompany.pc;

public class RAM implements Displayable {
    private double totalCapacity;
    private double usedMemory;
    
    public RAM(){
       totalCapacity = 0;
       usedMemory = 0;
    }

    public RAM(double totalCapacity, double usedMemory) {
        if(Double.isFinite(totalCapacity) && totalCapacity>=0 && usedMemory>=0 && totalCapacity >=usedMemory){
        this.totalCapacity = totalCapacity;
        this.usedMemory = usedMemory;}
    }

    public double getTotalCapacity() {
        return totalCapacity;
    }

    public void setTotalCapacity(double totalCapacity) {
        if(Double.isFinite(totalCapacity) && totalCapacity>=0 && usedMemory>=0 && totalCapacity >= usedMemory){
            this.totalCapacity = totalCapacity;
        }
        else
            System.out.println("Used Memory Must be Less Than The Total Capacity");
        
    }

    public double getUsedMemory() {
        return usedMemory;
    }

    public void setUsedMemory(double usedMemory) {
        if(usedMemory >=0 && usedMemory <= totalCapacity){
        this.usedMemory = usedMemory;
        }
        else
            this.usedMemory = 0;
    }
    
    public boolean allocate(double amount) {
        if (amount >= 0 && amount <= (totalCapacity-usedMemory)){
            usedMemory+=amount;
            return true;
        }
        else
            {
            System.out.println("Not Enough Memory");
            return false;}
 
    }
    
    public boolean relaese(double amount){
        if(amount>=0 && amount <=usedMemory){
        usedMemory-=amount;
        return true;
        }
        else
        {
            System.out.println("Amount is More Than The Used Memory");
            return false;}
    }

    @Override
    public String displaySpecs() {
        return "RAM--> " + " Total Capacity: " + totalCapacity + " GB"+ ", Used Memory: " + usedMemory + " GB" + " Available Memory: " + (totalCapacity-usedMemory) + " GB";
    }
    
    
    
}
