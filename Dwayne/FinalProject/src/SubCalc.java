/**********************************
 * SubCalc.java
 * Computes custom subnet masks
 * @author Anthony Mayes
 * @version 2.00
 *********************************/
import java.util.ArrayList;
import java.util.Scanner;

public class SubCalc {
  public static void main(String[] args) {

    ArrayList<Subnet> mySubnet = new ArrayList<Subnet>();
    int[] aArray = new int[9];  
    int[] aArrayS = new int[9];
    int[] noIPsA = new int[9];
    int[] bArray = new int[16];
    int[] bArrayS = new int[16];
    int[] noIPsB = new int[16];
    int[] cArray = new int[8];
    int[] cArrayS = new int[8];
    int[] noIPsC = new int[8];
   
    Cscreen ScreenC = new Cscreen();

    subA a = new subA();
    subB b = new subB();
    subC c = new subC(); 
   
    mySubnet.add(new subA());
    mySubnet.add(new subB());
    mySubnet.add(new subC());

    Scanner keyboard = new Scanner(System.in);
    ScreenC.CScreen();
    System.out.println("                               Welcome to the Subnet Calculator");
    System.out.println();
    System.out.println("This calculator can be used to find the correct subnet mask when you need");
    System.out.println("IP addresses for devices on your network.  Subnets are great way to isolate");
    System.out.println("devices and users belonging to specific departments or small home networks that share common goals.");
    System.out.println("It also provides isolation and security between groups giving you the control of access to a subnet");
    System.out.println("simply by giving a device an IP address belonging to that specific subnet.");
    System.out.println("So just plan the amount of IP addresses you may need**, then choose the correct");
    System.out.println("Calculator that will give you the custom subnet mask, max no. of subnets available and max no. of IPs  on each subnet.");
    System.out.println();
    System.out.println("**You should choose a slightly larger amount of IPs that what you would need to provide");
    System.out.println("available IPs for static devices(manually assigned IPs) or future IP needs.");
    System.out.println();
    System.out.println();
    System.out.println("Please press 'Enter key' to view subnet ranges for each calculator...");
        try
        {
            System.in.read();
            keyboard.nextLine();
        }  
        catch(Exception e)
        {}  
        ScreenC.CScreen();
    for (Subnet sub : mySubnet){
      System.out.println(sub);
      ScreenC.CScreen();
      System.out.println( "                          Class A Calculator");
      System.out.println();
      System.out.println("This calculator should be used by large orginizations...");
      System.out.println();
      System.out.println("These are class A ranges showing the custom netmask(CSN) first...");
      System.out.println("Then showing the number of available subnets remaining including custom netmask");
      System.out.println("Finally, showing the max number of IP Addresses on each subnet...");
      System.out.println();
      System.out.println();
      a.processArrayA(aArray,aArrayS,noIPsA);
      System.out.println();
      System.out.println("Press Enter key to continue...");
        try
        {
            System.in.read();
            keyboard.nextLine();
            ScreenC.CScreen();
        }  
        catch(Exception e)
        {}  
        System.out.println( "                          Class B Calculator");
        System.out.println();
        System.out.println("This calculator should be used by medium sized orginizations...");
        System.out.println();
        System.out.println("These are class B ranges showing the custom netmask(CSN) first...");
        System.out.println("Then showing the number of available subnets remaining including custom netmask");
        System.out.println("***Finally, showing the max number of IP Addresses on each subnet...");
        System.out.println();
        System.out.println("***If you need a large number of subnets use Class B to achieve this...");
        b.processArrayB(bArray,bArrayS,noIPsB); 
        System.out.println();
        System.out.println("Press Enter key to continue...");        
        try
        {
            System.in.read();
            keyboard.nextLine();
        }  
        catch(Exception e)
        {}  
        ScreenC.CScreen();
        System.out.println( "                          Class C Calculator");
        System.out.println();
        System.out.println("This calculator should be used for small orginizations or small home networks...");
        System.out.println();
        System.out.println("These are class C ranges showing the custom netmask(CSN) first...");
        System.out.println("Then showing the number of available subnets remaining including custom netmask");
        System.out.println("Finally, showing the max number of IP Addresses on each subnet...");
        System.out.println();
        System.out.println("On the next screen, you will be able to choose the appropriate calculator based on how many IP Addresses you need");
        System.out.println();
        System.out.println();
        c.processArrayC(cArray,cArrayS,noIPsC);
        System.out.println();
        System.out.println("Press 'Enter' key to choose your calculator...");
        try
        {
            System.in.read();
            keyboard.nextLine();
        }  
        catch(Exception e)
        {}  
        ScreenC.CScreen();
        menu myMenu = new menu(); 
        myMenu.displayMenu();
        break;
      }
      keyboard.close();
      exitM exitmes = new exitM();
      exitmes.exitMes();
    }     
  }


