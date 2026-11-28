
package com.mycompany.pc;
import java.util.Scanner;
import java.util.ArrayList;

public class PC {

    public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
      ArrayList<Computer> computers = new ArrayList<>();
      CPU c1 = new CPU("r5-5600",6,2.5,0,0);
      RAM r1 = new RAM (32,2);
      Storage s1= new Storage("Kingston",2000,300);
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
                    11- Exit.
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
                  RAM ram = new RAM(scan.nextInt(),scan.nextInt());
                  System.out.println("Enter Storage Specifications: ");
                  scan.nextLine();
                  Storage storage = new Storage(scan.nextLine(),scan.nextInt(),scan.nextInt());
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
                          System.out.println("Enter Amount(Gb): ");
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
                          System.out.println("Enter Amount(Gb): ");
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
                          System.out.println("Free Capacity: " + computers.get(index6).getStorage().getFreeCapacity() + "Gb");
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
                          System.out.println("Enter Data Nmae and Space(Gb): ");
                          Data d = new Data(scan.nextLine(),scan.nextDouble());
                          Storage s = computers.get(index7).getStorage();
                          if(s.StoreData(d)){
                              for(Data file : s.getStoreddata()){
                                  System.out.println(file.displaySpecs());  
                              }
                              System.out.println(s.getFreeCapacity() + "Gb");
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
                                   System.out.println(st.getFreeCapacity() + "Gb");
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
                  
              case 11 :
                  System.exit(0);
                  break;

      }
           }while(true);
      
}
}


