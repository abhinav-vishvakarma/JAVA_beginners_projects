import java.util.Scanner;
import java.util.Random;

public class Dice_roller {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);       
        Random random = new Random();       
        int dice_rolled;
        int total = 0;


        System.out.println("Enter the number of dice to be rolled");
        dice_rolled = scanner.nextInt();
        if(dice_rolled > 0){
          for(int i = 0;i<dice_rolled;i++){
            System.out.println("you rolled "+dice_rolled);
            int Roll = random.nextInt(1,7);
            printdie(Roll);
            total = total + Roll; 
          }
          System.out.println("the total of you points are "+total);
        }
        else{
            System.out.println("Invalid number of dice");
        }
        scanner.close();

    }
    static void printdie(int Roll){
        String die1 = """
                  ---------
                  |       |
                  |   ●   |
                  |       |
                  ---------
        """;
        String die2 = """
                  ---------
                  | ●     |
                  |       |
                  |     ● |
                  ---------
        """;
        String die3 = """
                  ---------
                  | ●     |
                  |   ●   |
                  |     ● |
                  ---------
        """;
        String die4 = """
                  ---------
                  | ●   ● |
                  |       |
                  | ●   ● |
                  ---------
        """;
        String die5 = """
                  ---------
                  | ●   ● |
                  |   ●   |
                  | ●   ● |
                  ---------
        """;
        String die6 = """
                  ---------
                  | ●   ● |
                  | ●   ● |
                  | ●   ● |
                  ---------
        """;

        switch(Roll){
         case 1 -> System.out.println(die1); 
         case 2 -> System.out.println(die2); 
         case 3 -> System.out.println(die3); 
         case 4 -> System.out.println(die4); 
         case 5 -> System.out.println(die5); 
         case 6 -> System.out.println(die6); 
         default->System.out.println("invalid roll");
        }
        
        
         
    }
}
