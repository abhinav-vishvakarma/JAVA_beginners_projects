import java.util.Scanner;

public class Quizgame{
    public static void main(String[] args){
        String[] questions = { 
        "1. Which method of the Object class is used to create a shallow copy of an object?",
        "2. Which keyword prevents a method from being overridden?",
        "3. What is the output of System.out.println(10 + 20 + \"Java\")?",
        "4. Which interface is the parent of all Java collection interfaces?",
        "5. Which keyword is used to access the immediate parent class constructor?"
         };

        String[][] Options = {
            {"1.copy()","2.clone()","3.duplicate()","4.new()"},
            {"1.static","2.private","3.final","4.abstract"},
            {"1.1020Java","2.30Java","3.Java30","4.Compilation error"},
            {"1.List","2.Iterable","3.Collection","4.Map"},
            {"1.this","2.super","3.extends","4.parent"}
        } ;
        String check;
        int [] answers = {2,3,2,3,2};
        int guess;
        int score = 0;
        Scanner scanner = new Scanner(System.in); 

        System.out.println("""
     ____________________________________

            WELCOME TO THE QUIZZZ
      +5 points for every correct answer 
     ____________________________________
            """);

        for(int i = 0;i<questions.length;i++){
                System.out.println(questions[i]);

             for(String s:Options[i]){
                System.out.println(s);
             }
                System.out.println();
                System.out.println("Enter your guess");
                guess= scanner.nextInt();
                 System.out.println();
               while(guess<1||guess>4){
                 System.out.println("INVALID ANSWER ENTER AGAIN.");
                 guess = scanner.nextInt();
                 System.out.println();
               }
                if(guess==answers[i]){
                    score += 5;
                }
                else{
                    score -= 1;
                }

        }   
        System.out.println("YOUR TOTAL SCORE IS ");
        System.out.println(score+" / 25");
        System.out.println("to check the answers press 'C'");
        check = scanner.next();
        if(check.equalsIgnoreCase("C")){
            for (int i = 0;i<answers.length;i++){
                System.out.print((i+1)+" ques answer is:- ");
                System.out.println(Options[i][answers[i]]);
            }
        }
        else{
            System.out.println("enter valid command");
        }
        System.out.println("***THANK U FOR PLAYING***");
        
        scanner.close();
       

    }
}