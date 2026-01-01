import java.util.Scanner;

public class subB extends Subnet{
    
    public void processArrayB(int[] arr, int[]arr2, int[]arr3) {   
        int t = 256;
        int s = 256; //subnet decrament bit stop range  s^2 start at 256 stop at 2
        int r = 1; //subnet incrament bit start range r^2 start at 1 stop at 256
        int begLN = 255; //minus custom subnet mask value
        int val = 65384; //max amount of IP addresses for Class A
        @SuppressWarnings("unused")
        int subAMT;
        
        for (int x = 1; x < arr.length-1; x++){
            val = val /  + 2;
            s = s / 2;
            arr[x] = begLN - s+1;
            r = r * 2;
            arr2[x] = r;
            arr3[x] = val-1;
            subAMT = arr2[x];
            if (r > 256){
                t = t / 2;
                System.out.println("CSN: 255.255.255." + (arr[x] - t)  + "  " + "No of Subs: " + arr2[x] + "   " + "  Max No of IPs on each subnet: " + arr3[x]);
            } else{
            System.out.println("CSN: 255.255." + arr[x] + ".0" + "  " + "No of Subs: " + arr2[x] + "   " + "  Max No of IPs on each subnet: " + arr3[x]);  
            }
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
        Cscreen clearS = new Cscreen();
        menu myMenu = new menu();
       
        if (ipAMT > 255 & ipAMT < 65535){
            Cscreen ScreenC = new Cscreen();
            ScreenC.CScreen();
            //System.out.println("Welcome to B Calc");
            System.out.println("                    Class B Subnet Calculator");
            System.out.println();
            System.out.println("You entered: " + ipAMT + " IP addresses!!!");     
            System.out.println();           
            subB b = new subB();
            int[] arr = new int[15]; 
            int[] arr2 = new int[15]; 
            int[] arr3 = new int[15]; 
            b.processArrayB(arr, arr2, arr3);

            if (ipAMT > 32768){
                System.out.println();
                System.out.println("Network Mask: 255.255.0.0");
                System.out.println("The whole Class B network");
                System.out.println("Max No of IP's on Class B network: 65534");
                System.out.println();
               }
               if (ipAMT > 16384 & ipAMT < 32767){
                cMask = arr[1];
                sNO = arr2[1];
                bitCount = 128;
                System.out.println();
                System.out.println("Custom Subnet Mask: 255.255." + (arr[1] + ".0"));
                System.out.println("Number of Subnets: " + arr2[1]);
                System.out.println("Max No of IP's on each Subnet: " + (arr3[1]+1));
                System.out.println();  
               } 
               if (ipAMT > 8192 & ipAMT < 16384){
                cMask = arr[2];
                bitCount = 64;
                sNO = arr2[2];
                System.out.println();
                System.out.println("Custom Subnet Mask: 255.255." + (arr[2] + ".0"));
                System.out.println("Number of Subnets: " + arr2[2]);
                System.out.println("Max No of IP's on each Subnet: " + (arr3[2]+1));
                System.out.println();  
               } 
               if (ipAMT > 4094 & ipAMT < 8192){
                cMask = arr[3];
                bitCount = 32;
                sNO = arr2[3];
                System.out.println();
                System.out.println("Custom Subnet Mask: 255.255." + (arr[3] + ".0"));
                System.out.println("Number of Subnets: " + arr2[3]);
                System.out.println("Max No of IP's on each Subnet: " + (arr3[3]+1));
                System.out.println();  
               }
               if (ipAMT > 2047 & ipAMT < 4094){
                cMask = arr[4];
                bitCount = 16;
                sNO = arr2[4];
                System.out.println();
                System.out.println("Custom Subnet Mask: 255.255." + (arr[4] + ".0"));
                System.out.println("Number of Subnets: " + arr2[4]);
                System.out.println("Max No of IP's on each Subnet: " + (arr3[4]+1));
                System.out.println();  
               }
               if (ipAMT > 1024 & ipAMT < 2047){
                cMask = arr[5];
                bitCount = 8;
                sNO = arr2[5];
                System.out.println();
                System.out.println("Custom Subnet Mask: 255.255." + (arr[5] + ".0"));
                System.out.println("Number of Subnets: " + arr2[5]);
                System.out.println("Max No of IP's on each Subnet: " + (arr3[5]+1));
                System.out.println();  
               }
               if (ipAMT > 512 & ipAMT < 1024){
                cMask = arr[6];
                bitCount = 4;
                sNO = arr2[6];
                System.out.println();
                System.out.println("Custom Subnet Mask: 255.255." + (arr[6] + ".0"));
                System.out.println("Number of Subnets: " + arr2[6]);
                System.out.println("Max No of IP's on each Subnet: " + (arr3[6]+1));
                System.out.println();  
               }
               if (ipAMT > 255 & ipAMT < 512){
                cMask = arr[7];
                sNO = arr2[7];
                bitCount = 2;
                System.out.println();
                System.out.println("Custom Subnet Mask: 255.255." + (arr[7] + ".0"));
                System.out.println("Number of Subnets: " + arr2[7]);
                System.out.println("Max No of IP's on each Subnet: " + (arr3[7]+1));
                System.out.println();  
               }            
               
               System.out.println("The only remaining thing to do is choose a network ID for your subnet!!");
               System.out.println();
               System.out.println("The first Octect for Class B IP address should range between 128-191");
               System.out.println("Example: 140.1.0.0 or 190.200.0.0 would be appropriate network IDs for a class B subnet");
               System.out.println("The second Octect ranges from 0-255 and is a part of the network ID so the third octect is the subnet octect.");
               System.out.println("So using the last subnet out of the available subnets would be...");
               System.out.println("190.200." + cMask + ".0");
               System.out.println("255.255." + cMask + ".0  This would be subnet # " + sNO);
               System.out.println("The remaining " + (sNO - 1) + " subnets would start with 0 and increment by " + bitCount  + " ending with 255.255." + cMask + ".0");
    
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
