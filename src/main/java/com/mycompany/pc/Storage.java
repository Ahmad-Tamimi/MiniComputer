
package com.mycompany.pc;
import java.util.ArrayList;
public abstract class Storage implements Displayable {
    private String deviceName;
    private double totalCapacity;
    private double usedCapacity;
    private ArrayList<Data> storeddata = new ArrayList<>();
    
    public Storage(){
        this.deviceName = "null";
        this.totalCapacity = 0;
        this.usedCapacity = 0;
    }

    public Storage(String deviceName, int totalCapacity, double usedCapacity) {
        this.deviceName = deviceName;
        if(totalCapacity>=0 && usedCapacity>=0 && totalCapacity>= usedCapacity){
            this.totalCapacity = totalCapacity;
            this.usedCapacity = usedCapacity;
        }
        
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public double getTotalCapacity() {
        return totalCapacity;
    }

   public void setTotalCapacity(int totalCapacity) {
    if (totalCapacity >= 0 && usedCapacity>=0 && totalCapacity >= usedCapacity) {
        this.totalCapacity = totalCapacity;
    }
}

    public double getUsedCapacity() {
        return usedCapacity;
    }

    public void setUsedCapacity(int usedCapacity) {
        if(storeddata.isEmpty() && usedCapacity >=0 && usedCapacity <= totalCapacity){
        this.usedCapacity = usedCapacity;
        }
    
    }

    public ArrayList<Data> getStoreddata() {
        return new ArrayList<>(storeddata);
    }


    public double getFreeCapacity() {
        return totalCapacity-usedCapacity;
    }


    public abstract boolean readData(Data data);
    public abstract boolean writeData(Data data);

    public boolean StoreData(Data data){
        if(data != null && data.getSpace()>0 && Double.isFinite(data.getSpace()) && data.getSpace()<=getFreeCapacity()){
        storeddata.add(data);
        usedCapacity+= data.getSpace();
        return true;
        }
        else{
            System.out.println("No Available Space");
            return false;
        }
    }

    
  public boolean RemoveData(Data data) {
    for (int i = 0; i < storeddata.size(); i++) {
        Data d = storeddata.get(i);

        if (d.equals(data)) {
            storeddata.remove(i);
            usedCapacity-= d.getSpace();
            return true;
        }
    }
    return false;
}
 

    @Override
    public String displaySpecs() {
        return "Storage--> " + "deviceName: " + deviceName + ", totalCapacity: " + totalCapacity + " GB" + ", usedCapacity: " + usedCapacity +" GB"+ ", freeCapacity: " + getFreeCapacity() + " GB";
    }
  
  
  
  
     
    
    
    
    
}
