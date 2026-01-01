import java.util.Scanner;

public class exitMtester {

public static void main(String[] args) {
    
 Scanner keyboard = new Scanner(System.in);
 exitM mTester = new exitM();
 Cscreen clearS = new Cscreen();

    System.out.println("Press Enter key to see Exit Message...");
    try
    {
        System.in.read();
        keyboard.nextLine();
        clearS.CScreen();
        mTester.exitMes();
    }  
    catch(Exception e)
    {}    
   keyboard.close();   
 }
}

