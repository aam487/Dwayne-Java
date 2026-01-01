public class SubCtester {

 public static void main(String[] args) {
    
    subC classa = new subC();
    Cscreen clearS = new Cscreen();
        
    try { //PLEASE PRESS EXIT (4) TO TEST THIS TRY METHOD FOR CLASS C CALCULATOR!!!
        clearS.CScreen();
        System.out.println("Please enter Class C IP amount <2 - 254");
        classa.ipAMT();
        if (classa.ipAMT > 1 & classa.ipAMT < 255){
        System.out.println("The correct amount of IP addresses were entered!!");
        System.exit(0);
        } else {
            System.out.println("Wrong Amount of IPs were entered for class C");
            System.exit(0);
        } 
    } catch (Exception e) {
        e.printStackTrace();
       }
      }
    }


