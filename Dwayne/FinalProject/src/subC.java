import java.util.Scanner;

public class subC extends Subnet {

    public void processArrayC(int[] arr, int[]arr2, int[]arr3) {   

        int s = 256; //subnet decrament bit start range s^2 stop at 2
        int r = 1; //subnet incrament bit start range r^2 start at 1 stop at 256
        int begLN = 255; //minus custom subnet mask value
        int val = 254; //max amount of IP addresses for Class A
       
        for (int x = 1; x < arr.length-1; x++){
            val = val /  + 2;
            s = s / 2;
            arr[x] = begLN - s+1;
            r = r * 2;
            arr2[x] = r;
            arr3[x] = val-1;
            System.out.println("CSN: 255.255.255." + arr[x]  + "  " + "No of Subs: " + arr2[x] + "   " + "  Max No of IPs on each subnet: " + arr3[x]);  
           }           
       }

    @Override
    public int ipAMT(){
        int cMask = 0;
        int sNO = 0;
        int bitCount = 1;
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Please enter IP amount ");
        ipAMT = keyboard.nextInt();
        
        menu myMenu = new menu();
        Cscreen clearS = new Cscreen();
    
        if (ipAMT < 255){
            Cscreen ScreenC = new Cscreen();
            ScreenC.CScreen();
            //System.out.println("Welcome to C Calc");
            System.out.println("                    Class C Subnet Calculator");
            System.out.println();
            System.out.println("You entered: " + ipAMT + " IP addresses!!!");
            System.out.println();
            subC c = new subC();
            int[] arr = new int[8]; 
            int[] arr2 = new int[8]; 
            int[] arr3 = new int[8]; 
            c.processArrayC(arr, arr2, arr3);

            if (ipAMT > 128){
                System.out.println();
                System.out.println("Network Mask: 255.255.255.0");
                System.out.println("The whole Class C network");
                System.out.println("Max No of IP's on Class C network: 254");
                System.out.println();
               }
            if (ipAMT > 64 & ipAMT < 127){
                cMask = arr[1];
                sNO = arr2[1];
                bitCount = 128;
                System.out.println();
                System.out.println("Custom Subnet Mask: 255.255.255." + (arr[1]));
                System.out.println("Number of Subnets: " + arr2[1]);
                System.out.println("Max No of IP's on each Subnet: " + (arr3[1]));
                System.out.println();  
               } 
            if (ipAMT > 32 & ipAMT < 62){
                cMask = arr[2];
                bitCount = 64;
                sNO = arr2[2];
                System.out.println();
                System.out.println("Custom Subnet Mask: 255.255.255." + (arr[2]));
                System.out.println("Number of Subnets: " + arr2[2]);
                System.out.println("Max No of IP's on each Subnet: " + (arr3[2]));
                System.out.println();    
            }
            if (ipAMT > 16 & ipAMT < 32){
                cMask = arr[3];
                bitCount = 32;
                sNO = arr2[3];
                System.out.println();
                System.out.println("Custom Subnet Mask: 255.255.255." + (arr[3]));
                System.out.println("Number of Subnets: " + arr2[3]);
                System.out.println("Max No of IP's on each Subnet: " + (arr3[3]));
                System.out.println();
               }
            if (ipAMT > 8 & ipAMT < 16){
                cMask = arr[4];
                bitCount = 16;
                sNO = arr2[4];
                System.out.println();
                System.out.println("Custom Subnet Mask: 255.255.255." + (arr[4]));
                System.out.println("Number of Subnets: " + arr2[4]);
                System.out.println("Max No of IP's on each Subnet: " + (arr3[4]));
                System.out.println();
               }   
            if (ipAMT >= 3 & ipAMT < 8){
                cMask = arr[5];
                bitCount = 8;
                sNO = arr2[5];
                System.out.println();
                System.out.println("Custom Subnet Mask: 255.255.255." + (arr[5]));
                System.out.println("Number of Subnets: " + arr2[5]);
                System.out.println("Max No of IP's on each Subnet: " + (arr3[5]));
                System.out.println();
               }
               if (ipAMT >= 2 & ipAMT < 3){
                cMask = arr[6];
                bitCount = 4;
                sNO = arr2[6];
                System.out.println();
                System.out.println("Custom Subnet Mask: 255.255.255." + (arr[6]));
                System.out.println("Number of Subnets: " + arr2[6]);
                System.out.println("Max No of IP's on each Subnet: " + (arr3[6]));
                System.out.println();
               }
               if (ipAMT == 1){
                System.out.println();
                System.out.println("NO IPs Available...for 255.255.255.254 and 255.255.255.255!!");
                System.out.println();
               }     

               System.out.println("The only remaining thing to do is choose a network ID for your subnet!!");
               System.out.println();
               System.out.println("The first Octect for Class C IP address should range between 192-223");
               System.out.println("Example: 192.168.1.0 or 222.0.5.0 would be appropriate network IDs for a class C subnet");
               System.out.println("The second and third Octects range from 0-255 and is a part of the network ID so the last octect is the subnet octect.");
               System.out.println("So using the last subnet out of the available subnets would be...");
               System.out.println("192.168.1." + cMask);
               System.out.println("255.255.255." + cMask + "  This would be subnet # " + sNO);
               System.out.println("The remaining " + (sNO - 1) + " subnets would start with 0 and increment by " + bitCount + " ending with 255.255.255." + cMask);

            String readString = keyboard.nextLine();
            while(readString!=null) {
                System.out.println(readString);
                System.out.println("Press the Enter Key");
                   
               if (readString.isEmpty()) {
                   System.out.println("");
                }
                 if (keyboard.hasNextLine()) {
                    clearS.CScreen();
                    myMenu.displayMenu();
                    break;
                 } 
              }          
          }else{
           clearS.CScreen();
           System.out.println("Wrong calculator for the amount entered!!!");
           myMenu.displayMenu();
          }
       keyboard.close();
       return this.ipAMT;
    }
   protected int ipAMT;
   }










