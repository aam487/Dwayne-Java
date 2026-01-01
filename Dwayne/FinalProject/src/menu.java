import java.util.InputMismatchException;
import java.util.Scanner;


public class menu {
 public int ch = 0;
    public void displayMenu(){

    //int ch = 0;
    subA a = new subA();
    subB b = new subB();
    subC c = new subC();        
        
          System.out.println("        ************************************************************************");
          System.out.println("        *                                                                      *");
          System.out.println("        *                                                                      *");
          System.out.println("        *                      The Subnet Calculator                           *");
          System.out.println("        *                                                                      *");
          System.out.println("        *                                                                      *");
          System.out.println("        *           Please select the Subnet Calculator you want...            *");
          System.out.println("        *                                                                      *");
          System.out.println("        *                      1.) Class A Calculator                          *");
          System.out.println("        *                      2.) Class B Calculator                          *");
          System.out.println("        *                      3.) Class C Calculator                          *");
          System.out.println("        *                      4.) Exit....                                    *");
          System.out.println("        *                                                                      *");
          System.out.println("        *                                                                      *");
          System.out.println("        *                                                                      *");
          System.out.println("        *                                                                      *");
          System.out.println("        ************************************************************************");
          System.out.println();
          Scanner keyboard = new Scanner(System.in);

          try {
          System.out.println("Please enter your choice...");
          ch = keyboard.nextInt();         

          while (ch != 4 || ch > 4 || ch < 1){
            if (ch == 1){
              a.ipAMT();
              break;  
            }
            if (ch == 2){
              b.ipAMT();
              break;
            }
            if (ch == 3){
              c.ipAMT();
              break; 
            }
            if (ch == 4){
              break;
            }  else {
              System.out.println("Invalid input. Please re-enter your choice...Thanks");
              keyboard.nextLine();
              ch = keyboard.nextInt();
            }      
          } 
          } catch (InputMismatchException e){
           // System.out.println("Invalid input. Please re-enter your choice...Thanks");
            while(true){
              if (keyboard.hasNextInt()){
              ch = keyboard.nextInt();
              while (ch != 4 || ch > 4 || ch < 1){
                if (ch == 1){
                  a.ipAMT();
                  break;  
                }
                if (ch == 2){
                  b.ipAMT();
                  break;
                }
                if (ch == 3){
                  c.ipAMT();
                  break; 
                }
                if (ch == 4){
                  break;
                }  else {
                  System.out.println("Invalid input. Please re-enter your choice...Thanks");
                  keyboard.nextLine();
                  ch = keyboard.nextInt();      
                }             
               } 
              //
             break;
            } else {
              System.out.println("Invalid input. Please re-enter your choice...Thanks");
              keyboard.nextLine();
              //ch = keyboard.nextInt();
            }
          } 
        }
          keyboard.close();   
      } 

   public int tester(int ch2){

    ch2 = ch;
    
    return ch2;
   }



   }
