import java.util.Scanner;
import java.util.Random;
public class RockPaperSciss{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        String replay;
        String UserChoice;
        String compChoice;
        String[] choices = {"rock","paper","scissor"};
        System.out.println("""
            ----------------------
             WELCOME TO THE GAMEE
            ROCK , PAPER , SCISSOR
            ----------------------
        """);
        do {
     System.out.println("Enter your choice :-");
        UserChoice = scanner.nextLine().toLowerCase();
        if(!UserChoice.equals("rock")&&!UserChoice.equals("paper")&&!UserChoice.equals("scissor")){
            System.out.println("INVALID COMMAND");
            
        }
        
        compChoice = choices[random.nextInt(3)];
        System.out.println(compChoice+"  COMPUTER's CHOICE");
        if(compChoice.equals(UserChoice)){
           System.out.println("its a tie");
        }
        else if((UserChoice.equals("rock")&&compChoice.equals("scissor"))||(UserChoice.equals("scissor")&&compChoice.equals("paper"))
            ||(UserChoice.equals("paper")&&compChoice.equals("rock"))){
            System.out.println("USER WINSS!!!");
        }
        else{
            System.out.println("COMPUTER WINS");
        }
        System.out.println("want to play again (yes/no)");
        replay = scanner.nextLine().toLowerCase();
        } while (replay.equals("yes"));
       
        System.out.println("THANK U FOR PLAYING!!");
        
        scanner.close();


    }
}