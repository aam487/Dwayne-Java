public class SubBtester {
public static void main(String[] args) {

    subB classa = new subB();
    Cscreen clearS = new Cscreen();
        
    try { //PLEASE PRESS EXIT (4) TO TEST THIS TRY METHOD FOR CLASS B CALCULATOR!!!
        clearS.CScreen();
        System.out.println("Please enter Class B IP amount <256 - 65534");
        classa.ipAMT();
        if (classa.ipAMT > 256 & classa.ipAMT < 65534){
        System.out.println("The correct amount of IP addresses were entered!!");
        System.exit(0);
        } else {
            System.out.println("Wrong Amount of IPs were entered for class B");
            System.exit(0);
        } 
    } catch (Exception e) {
        e.printStackTrace();
      
       }
      }
}



