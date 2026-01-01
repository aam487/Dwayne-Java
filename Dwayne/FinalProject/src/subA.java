import java.util.Scanner;

public class subA extends Subnet {

    public void processArrayA(int[] arr, int[] arr2, int[] arr3) {   

        int s = 256; //subnet decrament bit start range s^2 stop at 2
        int r = 1; //subnet incrament bit start range s^2 start at 1 stop at 256
        int begLN = 255; //minus custom subnet mask value
        int val = 16777214; //max amount of IP addresses for Class A
        
        for (int x = 1; x < arr.length; x++){
            val = val /  + 2;
            s = s / 2;
            arr[x] = begLN - s+1;
            r = r * 2;
            arr2[x] = r;
            arr3[x] = val-1;
           System.out.println("CSN: 255." + arr[x] + ".0" + ".0" + "  " + "No of Subs: " + arr2[x] + "   " + "   Max No of IPs on each subnet: " + arr3[x]);  
       }
   }

    @Override
    public int ipAMT(){
        int cMask = 0;
        int sNO = 0;
        int bitCount = 1;
        Cscreen clearS = new Cscreen();
        menu myMenu = new menu();

        Scanner keyboard = new Scanner(System.in);
       
        System.out.println("Please enter IP amount ");
        ipAMT = keyboard.nextInt(); 

       if (ipAMT > 65535){
         Cscreen ScreenC = new Cscreen();
         ScreenC.CScreen();
         System.out.println("                    Class A Subnet Calculator");
         System.out.println();
         System.out.println("You entered: " + ipAMT + " IP addresses!!!");
         System.out.println();
         subA a = new subA();
         int[] arr = new int[8]; 
         int[] arr2 = new int[8]; 
         int[] arr3 = new int[8]; 
         a.processArrayA(arr, arr2, arr3);

         if (ipAMT > 8388607){
            System.out.println();
            System.out.println("Network Mask: 255.0.0.0");
            System.out.println("The whole Class A network");
            System.out.println("Max No of IP's on Class A network: 16,777,214");
            System.out.println();
           }
           if (ipAMT > 4194304 & ipAMT < 8388608){
            cMask = arr[1];
            sNO = arr2[1];
            bitCount = 128;
            System.out.println();
            System.out.println("Custom Subnet Mask: 255." + (arr[1] + ".0.0"));
            System.out.println("Number of Subnets: " + arr2[1]);
            System.out.println("Max No of IP's on each Subnet: " + (arr3[1]+1));
            System.out.println();  
           } 
           if (ipAMT > 2097152 & ipAMT < 4194304){
            cMask = arr[2];
            bitCount = 64;
            sNO = arr2[2];
            System.out.println();
            System.out.println("Custom Subnet Mask: 255." + (arr[2] + ".0.0"));

            System.out.println("Number of Subnets: " + arr2[2]);
            System.out.println("Max No of IP's on each Subnet: " + (arr3[2]+1));
            System.out.println();  
           } 
           if (ipAMT > 1048576 & ipAMT < 2097152){
            cMask = arr[3];
            bitCount = 32;
            sNO = arr2[3];
            System.out.println();
            System.out.println("Custom Subnet Mask: 255." + (arr[3] + ".0.0"));
            System.out.println("Number of Subnets: " + arr2[3]);
            System.out.println("Max No of IP's on each Subnet: " + (arr3[3]+1));
            System.out.println();  
           } 
           if (ipAMT > 524288 & ipAMT < 1048576){
            cMask = arr[4];
            bitCount = 16;
            sNO = arr2[4];
            System.out.println();
            System.out.println("Custom Subnet Mask: 255." + (arr[4] + ".0.0"));
            System.out.println("Number of Subnets: " + arr2[4]);
            System.out.println("Max No of IP's on each Subnet: " + (arr3[4]+1));
            System.out.println();  
           } 
           if (ipAMT > 262144 & ipAMT < 524288){
            cMask = arr[5];
            bitCount = 8;
            sNO = arr2[5];
            System.out.println();
            System.out.println("Custom Subnet Mask: 255." + (arr[5] + ".0.0"));
            System.out.println("Number of Subnets: " + arr2[5]);
            System.out.println("Max No of IP's on each Subnet: " + (arr3[5]+1));
            System.out.println();  
           } 
           if (ipAMT > 131072 & ipAMT < 262144){
            cMask = arr[6];
            bitCount = 4;
            sNO = arr2[6];
            System.out.println();
            System.out.println("Custom Subnet Mask: 255." + (arr[6] + ".0.0"));
            System.out.println("Number of Subnets: " + arr2[6]);
            System.out.println("Max No of IP's on each Subnet: " + (arr3[6]+1));
            System.out.println();  
           } 
           if (ipAMT > 65534 & ipAMT < 131072){
            cMask = arr[7];
            sNO = arr2[7];
            bitCount = 2;
            System.out.println();
            System.out.println("Custom Subnet Mask: 255." + (arr[7] + ".0.0"));
            System.out.println("Number of Subnets: " + arr2[7]);
            System.out.println("Max No of IP's on each Subnet: " + (arr3[7]+1));
            System.out.println();  
           } 
           System.out.println("The only remaining thing to do is choose a network ID for your subnet!!");
           System.out.println();
           System.out.println("The first Octect for Class A IP address should range between 1-126 and is the subnet octect.");
           System.out.println("Example: 7.0.0.0 or 122.0.0.0 would be appropriate network IDs for a class A subnet");
           System.out.println("So using the last subnet out of the available subnets would be...");
           System.out.println("7." + cMask + ".0.0");
           System.out.println("255." + cMask + ".0.0  This would be subnet # " + sNO);
           System.out.println("The remaining " + (sNO - 1) + " subnets would start with 0 and increment by " + bitCount + " ending with 255." + cMask + ".0.0");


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
       return ipAMT;
    }
    protected int ipAMT;       
}
