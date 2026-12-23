import java.util.Random;
import java.util.Scanner;

public class RockPaperSciss {
   public RockPaperSciss() {
   }

   public static void main(String[] var0) {
      Scanner scanner = new Scanner(System.in);
      Random random = new Random();
      String UserChoice;
      String CompChoice;
      String replay = "yes";

      String[] choices = new String[]{"rock", "paper", "scissor"};
      System.out.println("""   
        ------------------------
          WELCOME TO THE GAMEE
         ROCK , PAPER , SCISSOR
        ------------------------
             """);
         
      do {
         System.out.println("Enter your choice :-");
        UserChoice = scanner.nextLine().toLowerCase();
         if (!UserChoice.equals("rock") && !UserChoice.equals("paper") && !UserChoice.equals("scissor")) {
            System.out.println("INVALID COMMAND");
            continue;
         }
         CompChoice = choices[random.nextInt(3)];
         System.out.println(CompChoice + "  COMPUTER's CHOICE");

         if (CompChoice.equals(UserChoice)) {
            System.out.println("its a tie");
         }
          else if ((UserChoice.equals("rock") && CompChoice.equals("scissor")) ||
          (UserChoice.equals("scissor") && CompChoice.equals("paper")) ||
           (UserChoice.equals("paper") && CompChoice.equals("rock"))) {
            System.out.println("USER WINS!!!!");
         }
          else {
            System.out.println("COMPUTER WINSS");
         }

         System.out.println("want to play again (yes/no)");
         replay = scanner.nextLine().toLowerCase();
      } while(replay.equals("yes"));

      System.out.println("THANK U FOR PLAYING!!");

      scanner.close();
   }
}

