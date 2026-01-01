import java.util.Scanner;

public class CscreenTester {

public static void main(String[] args) {

    Scanner keyboard = new Scanner(System.in);
    Cscreen clearS = new Cscreen();

    System.out.println("Press Enter key to Clear Screen...");
    try
    {
        System.in.read();
        keyboard.nextLine();
        clearS.CScreen();
    }  
    catch(Exception e)
    {}    
   keyboard.close();   
}




}
