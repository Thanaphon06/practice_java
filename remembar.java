import java.util.Random;
import java.util.Scanner;
public class remembar {

      public String[] allmenu = { "Thai Tea", "Green Tea", "Coffee", "Latte" };
      public String[] menu_ANS = new String[2];

      public static void main(String[] args) {
          boolean isCorrect = false;
          int point = 0;
        
          Scanner answ_user = new Scanner(System.in);

            remembar menu = new remembar();

          Random random_number_for_menu = new Random();
          for (int i = 0; i < 2; i++) {
              int ranNum = random_number_for_menu.nextInt(4);
              menu.menu_ANS[i] = menu.allmenu[ranNum];
          }
        
          for (String menuItem : menu.menu_ANS) {
              System.out.println(menuItem);
          }

          System.out.println("Are u Ready? : [Y/n]");
          String start_input = answ_user.nextLine();
          if (start_input.equalsIgnoreCase("y")) {
            System.out.print("\033[H\033[2J");
            System.out.flush();
          }

          
          ///////////////////////////////////////////////
          do {
          
          System.out.print("Type something you rermember: ");
          String user_input = answ_user.nextLine();
          
          for (int j = 0; j < menu.menu_ANS.length; j++) {
              if (user_input.equalsIgnoreCase(menu.menu_ANS[j])) {
                  isCorrect = true;
                  System.out.println("Yes u got it!");
                  menu.menu_ANS[j] = null;
                  point++;
                  break;
              }

          }

          if (point == 1) {
              break;
          }
            
          } while (isCorrect);

          if (isCorrect) {
            System.out.println("Thank nakub");
          }
          if (!isCorrect) {
              System.out.println("You lost T-T");
          }
          

    }
      

}
