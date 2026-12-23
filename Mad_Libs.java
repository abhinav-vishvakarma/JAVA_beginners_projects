import java.util.Scanner;

public class Mad_Libs{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String noun;        
        String noun2;        
        String adjective1;        
        String verb;        
        String name;        
        String animal;   

        System.out.println("welcome buddy to the MAD LIBS gamess");
        System.out.println("Enter your name");
        name = scanner.nextLine();
        System.out.println("Enter a noun");
        noun = scanner.nextLine();
        System.out.println("Enter 2nd noun");
        noun2 = scanner.nextLine();
        System.out.println("Enter 1st adjective");
        adjective1 = scanner.nextLine(); 
        System.out.println("Enter 1st verb");
        verb = scanner.nextLine();
        System.out.println("Enter animal");
        animal = scanner.nextLine();
        
        System.out.println("One Monday morning," + name +" woke up feeling extremely " +adjective1+" It was supposed to be a normal day");
        System.out.println("but something very strange was about to happen.");
        System.out.println("After getting ready,"+name+" grabbed a "+ noun + " and rushed towards "+noun2+" . On the way, a huge "+animal);
        System.out.println("suddenly appeared and started "+verb+" in the middle of the road.");
        System.out.println("Everyone around started laughing, but "+name+" was completely "+noun2+". Without wasting another second, "+name+" decided to "+verb+" as fast as possible");
        System.out.println("Just when things couldn't get any stranger, a mysterious person appeared and handed "+ name + " a "+noun+" . The person whispered, \"You are the only one who can save the world!\"");
        System.out.println("And that's how "+name+" went from having an ordinary Monday to becoming the most unexpected hero in history!");

        scanner.close();

    }
}