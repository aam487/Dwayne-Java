public class SubAtester {

public static void main(String[] args) {

subA classa = new subA();
Cscreen clearS = new Cscreen();
    
try { //PLEASE PRESS EXIT (4) TO TEST THIS TRY METHOD FOR CLASS A CALCULATOR!!!
    clearS.CScreen();
    System.out.println("Please enter Class A IP amount <65534 - 16,777,214");
    classa.ipAMT();
    if (classa.ipAMT > 65534 & classa.ipAMT < 16777214){
    //clearS.CScreen();
    System.out.println("The correct amount of IP addresses were entered!!");
    System.exit(0);
    } else {
        //clearS.CScreen();
        System.out.println("Wrong Amount of IPs were entered for class A");
        System.exit(0);
    } 
} catch (Exception e) {
    e.printStackTrace();
  
   }
  }
}
