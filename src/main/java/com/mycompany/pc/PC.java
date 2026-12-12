
package com.mycompany.pc;
import java.util.Scanner;
import java.util.ArrayList;

public class PC {

    public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
      ArrayList<Computer> computers = new ArrayList<>();
      CPU c1 = new CPU("r5-5600",6,2.5,0,0);
      RAM r1 = new RAM (32,2);
      Storage s1= new HDD("Kingston",2000,300);
      Computer pc1 = new Computer("Hp",c1,r1,s1);
      computers.add(pc1);

      String menu = """
                    1- Creat a Computer.
                    2- Power On The Copmuter.
                    3- Power Off The Computer.
                    4- Display Harware Specifications.
                    5- Display Available and Used RAM.
                    6- Allocate Memory.
                    7- Release Memory.
                    8- Display Available Storage.
                    9- Store Data.
                    10- Release Data.
                    11- Read Data.
                    12- Replace CPU.
                    13- Replace RAM.
                    14- Replace Storage.
                    15- Connect Peripheral.
                    16- Disconnect Peripheral.
                    17- Display Connected Devices.
                    18- Exit.
                    """;
        
        
      do{
          System.out.println("Choose: ");
          System.out.println(menu);
          int ch = scan.nextInt();
          switch(ch){
              case 1:
                  scan.nextLine();
                  System.out.println("Enter Model: ");
                  String model = scan.nextLine();
                  System.out.println("Enter CPU Specifications: ");
                  CPU cpu = new CPU(scan.nextLine(),scan.nextInt(),scan.nextDouble(),scan.nextInt(),scan.nextInt());
                  System.out.println("Enter RAM Specifications: ");
                  RAM ram = new RAM(scan.nextDouble(),scan.nextDouble());
                  System.out.println("Enter Storage Specifications: ");
                  scan.nextLine();
                  Storage storage = createStorage(scan);
                  if (storage == null) break;
                  Computer pc = new Computer(model,cpu,ram,storage);
                  computers.add(pc);
                  for(Computer c : computers){
                      System.out.println(c.displaySpecs());
                  }
                  break;
                  
              case 2:
                  System.out.println("Choose a Computer: ");
                  for (int i=0; i<computers.size();i++){
                      Computer p = computers.get(i);
                      System.out.println((i+1)+"- " + p.getModel());
                  }
                      int index = scan.nextInt()-1;
                      if(index>=0 && index < computers.size()){
                          if(computers.get(index).PowerON()){
                          System.out.println(computers.get(index).PowerStatus());}
                      }
                      else
                          System.out.println("Invalid Computer Number.");
                  break;
                  
              case 3:
                  System.out.println("Choose a Computer: ");
                  for (int i=0; i<computers.size();i++){
                      Computer p = computers.get(i);
                      System.out.println((i+1)+"- " + p.getModel());
                  }
                      int index1 = scan.nextInt()-1;
                      if(index1>=0 && index1 < computers.size()){
                          if(computers.get(index1).PowerOFF()){
                          System.out.println(computers.get(index1).PowerStatus());}
                      }
                      else
                          System.out.println("Invalid Computer Number.");
                  break;
                  
              case 4:
                System.out.println("Choose a Computer: ");
                  for (int i=0; i<computers.size();i++){
                      Computer p = computers.get(i);
                      System.out.println((i+1)+"- " + p.getModel());
                  }
                      int index2 = scan.nextInt()-1;
                      if(index2>=0 && index2 < computers.size()){
                          System.out.println(computers.get(index2).displaySpecs());
                      }
                      else System.out.println("Invalid Computer Number");
                  break;
                  
              case 5:
                  System.out.println("Choose a Computer: ");
                  for (int i=0; i<computers.size();i++){
                      Computer p = computers.get(i);
                      System.out.println((i+1)+"- " + p.getModel());
                  }
                      int index3 = scan.nextInt()-1;
                      if(index3>=0 && index3 < computers.size()){
                          System.out.println(computers.get(index3).getRam().displaySpecs());
                      }
                      else System.out.println("Invalid Computer Number");
                  break;
                  
              case 6:
                  System.out.println("Choose a Computer: ");
                  for (int i=0; i<computers.size();i++){
                      Computer p = computers.get(i);
                      System.out.println((i+1)+"- " + p.getModel());
                  }
                      int index4 = scan.nextInt()-1;
                      if(index4>=0 && index4 < computers.size()){
                          System.out.println("Enter Amount(GB): ");
                          computers.get(index4).getRam().allocate(scan.nextDouble());
                          System.out.println(computers.get(index4).getRam().displaySpecs());
                      }
                      else
                          System.out.println("Invalid Computer Number");
                  break;
                  
              case 7:
            System.out.println("Choose a Computer: ");
                  for (int i=0; i<computers.size();i++){
                      Computer p = computers.get(i);
                      System.out.println((i+1)+"- " + p.getModel());
                  }
                      int index5 = scan.nextInt()-1;
                      if(index5>=0 && index5 < computers.size()){
                          System.out.println("Enter Amount(GB): ");
                          if(computers.get(index5).getRam().relaese(scan.nextDouble())){
                          System.out.println(computers.get(index5).getRam().displaySpecs());
                          }
                          
                      }
                      else
                              System.out.println("Invalid Computer Number");
                  break;
                  
              case 8:
                  System.out.println("Choose a Computer: ");
                  for (int i=0; i<computers.size();i++){
                      Computer p = computers.get(i);
                      System.out.println((i+1)+"- " + p.getModel());
                  }
                      int index6 = scan.nextInt()-1;
                      if(index6>=0 && index6 < computers.size()){
                          System.out.println("Free Capacity: " + computers.get(index6).getStorage().getFreeCapacity() + " GB");
                      }
                      else System.out.println("Invalid Computer Number");
                  break;
                  
   
              case 9:
                  System.out.println("Choose a Computer: ");
                  for (int i=0; i<computers.size();i++){
                      Computer p = computers.get(i);
                      System.out.println((i+1)+"- " + p.getModel());
                  }
                      int index7 = scan.nextInt()-1;
                      scan.nextLine();
                      if(index7>=0 && index7 < computers.size()){
                          System.out.println("Enter Data Nmae and Space(GB): ");
                          Data d = new Data(scan.nextLine(),scan.nextDouble());
                          Storage s = computers.get(index7).getStorage();
                          if(s.writeData(d)){
                              for(Data file : s.getStoreddata()){
                                  System.out.println(file.displaySpecs());  
                              }
                              System.out.println(s.getFreeCapacity() + " GB");
                          }
                          
                      }
                      else System.out.println("Invalid Computer Number");
                  break;
                  
              case 10:
                     System.out.println("Choose a Computer: ");
 
                     for (int i = 0; i < computers.size(); i++) {
                        Computer p = computers.get(i);
                        System.out.println((i + 1) + "- " + p.getModel());
                        }

                      int index8 = scan.nextInt() - 1;
                      if (index8 >= 0 && index8 < computers.size()) {
                      Storage st = computers.get(index8).getStorage();
                      ArrayList<Data> files = st.getStoreddata();
                      if (files.isEmpty()) {
                           System.out.println("No Stored Data.");
                        } 
                      else {
                             System.out.println("Stored Data: ");
                             for (int i = 0; i < files.size(); i++) {
                             System.out.println((i + 1) + "- " + files.get(i).displaySpecs());
                         }
                       System.out.println("Choose Data to Remove: ");
                       int dataIndex = scan.nextInt() - 1;
                       if (dataIndex >= 0 && dataIndex < files.size()) {
                               if (st.RemoveData(files.get(dataIndex))) {
                                   for(Data file : st.getStoreddata()){
                                       System.out.println(file.displaySpecs());
                                   }
                                   System.out.println(st.getFreeCapacity() + " GB");
                                  }
            } 
                       else
                       {
                            System.out.println("Invalid Data Number.");
                        }
        }

    } 
                      else {
                          System.out.println("Invalid Computer Number.");
                           }
    break;
                  
              case 11: {
                  Computer selected = chooseComputer(scan, computers);
                  if (selected == null) break;
                  Storage st = selected.getStorage();
                  ArrayList<Data> files = st.getStoreddata();
                  if (files.isEmpty()) { System.out.println("No Stored Data."); break; }
                  for (int i = 0; i < files.size(); i++)
                      System.out.println((i+1) + "- " + files.get(i).displaySpecs());
                  System.out.println("Choose Data to Read:");
                  int fileIndex = scan.nextInt()-1;
                  if (fileIndex >= 0 && fileIndex < files.size()) st.readData(files.get(fileIndex));
                  else System.out.println("Invalid Data Number.");
                  break;
              }
              case 12: {
                  Computer selected = chooseComputer(scan, computers);
                  if (selected == null || !selected.canUpgrade()) break;
                  scan.nextLine();
                  System.out.println("Enter CPU model, cores and clock speed:");
                  String cpuModel = scan.nextLine();
                  int coreCount = scan.nextInt();
                  double speed = scan.nextDouble();
                  if (coreCount <= 0 || speed <= 0 || !Double.isFinite(speed)) {
                      System.out.println("Invalid CPU specifications."); break;
                  }
                  selected.setCpu(new CPU(cpuModel, coreCount, speed, 0, 0));
                  System.out.println(selected.getCpu().displaySpecs());
                  break;
              }
              case 13: {
                  Computer selected = chooseComputer(scan, computers);
                  if (selected == null || !selected.canUpgrade()) break;
                  System.out.println("Enter new RAM capacity (GB):");
                  double capacity = scan.nextDouble();
                  if (capacity <= 0 || !Double.isFinite(capacity)) {
                      System.out.println("Invalid RAM capacity."); break;
                  }
                  selected.setRam(new RAM(capacity, 0));
                  System.out.println(selected.getRam().displaySpecs());
                  break;
              }
              case 14: {
                  Computer selected = chooseComputer(scan, computers);
                  if (selected == null || !selected.canUpgrade()) break;
                  scan.nextLine();
                  Storage replacement = createStorage(scan);
                  if (replacement != null) {
                      selected.setStorage(replacement);
                      System.out.println(selected.getStorage().displaySpecs());
                  }
                  break;
              }
              case 15: {
                  Computer selected = chooseComputer(scan, computers);
                  if (selected == null) break;
                  System.out.println("1- Keyboard  2- Printer");
                  int type = scan.nextInt();
                  if (type != 1 && type != 2) { System.out.println("Invalid device type."); break; }
                  scan.nextLine();
                  System.out.println("Enter device name:");
                  String name = scan.nextLine();
                  Connectable device;
                  if (type == 1) device = new Keyboard(name);
                  else device = new Printer(name);
                  selected.connectDevice(device);
                  break;
              }
              case 16: {
                  Computer selected = chooseComputer(scan, computers);
                  if (selected == null) break;
                  ArrayList<Connectable> devices = selected.getDevices();
                  if (devices.isEmpty()) { System.out.println("No Connected Devices."); break; }
                  for (int i = 0; i < devices.size(); i++)
                      System.out.println((i+1) + "- " + devices.get(i).getName());
                  System.out.println("Choose device to disconnect:");
                  int deviceIndex = scan.nextInt()-1;
                  if (deviceIndex >= 0 && deviceIndex < devices.size())
                      selected.disconnectDevice(devices.get(deviceIndex));
                  else System.out.println("Invalid Device Number.");
                  break;
              }
              case 17: {
                  Computer selected = chooseComputer(scan, computers);
                  if (selected != null) selected.displayDevices();
                  break;
              }
              case 18 :
                  scan.close();
                  return;

      }
           }while(true);
      
}
    private static Storage createStorage(Scanner scan) {
        System.out.println("1- HDD  2- SSD");
        int type = scan.nextInt();
        if (type != 1 && type != 2) { System.out.println("Invalid storage type."); return null; }
        scan.nextLine();
        System.out.println("Enter device name, total capacity (GB), used capacity (GB):");
        String name = scan.nextLine();
        int total = scan.nextInt();
        double used = scan.nextDouble();
        if (total <= 0 || used < 0 || used > total || !Double.isFinite(used)) {
            System.out.println("Invalid storage capacity."); return null;
        }
        if (type == 1) return new HDD(name, total, used);
        return new SSD(name, total, used);
    }

    private static Computer chooseComputer(Scanner scan, ArrayList<Computer> computers) {
        System.out.println("Choose a Computer:");
        for (int i = 0; i < computers.size(); i++)
            System.out.println((i+1) + "- " + computers.get(i).getModel());
        int index = scan.nextInt()-1;
        if (index >= 0 && index < computers.size()) return computers.get(index);
        System.out.println("Invalid Computer Number.");
        return null;
    }

}
