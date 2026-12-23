import java.util.Scanner;
public class W_n_Hconverter {
    public static void main(String[] args){
    //Weight and height converter.
    Scanner scanner = new Scanner(System.in);
     double weight;
     double height;
     double new_weight;
     double new_height;
     int option;
     char Wopt;
     char Hopt;

     System.out.println("Welcome to weight and height converter,\n     choose an option");
     System.out.println("option 1:- weight converter\nOption 2:- height converter");
     option = scanner.nextInt();

     if(option == 1){
        //weight converter
        System.out.println("a. kg -> gm \nb. kg -> lbs \nc. gm -> kg \nd. lbs -> kg");
        Wopt = scanner.next().charAt(0);
        if((Wopt=='a')||(Wopt=='A')){   //kg - gm

           System.out.println("Enter the weight in kg");
           weight = scanner.nextDouble();

           new_weight = weight*1000;

           System.out.println("the converted weight is "+new_weight+" gm");

        }

        else if((Wopt=='b')||(Wopt=='B')){   //kg - lbs

           System.out.println("Enter the weight in kg");
           weight = scanner.nextDouble();

           new_weight = weight* 2.20462;

           System.out.println("the converted weight is "+new_weight+" lbs");

        }

        else if((Wopt=='c')||(Wopt=='C')){   // gm - kg

           System.out.println("Enter the weight in gm");
           weight = scanner.nextDouble();

           new_weight = weight / 1000;

           System.out.println("the converted weight is "+new_weight+" kg");

        }

        else if((Wopt=='d')||(Wopt=='D')){   //lbs - kg

           System.out.println("Enter the weight in lbs");
           weight = scanner.nextDouble();

           new_weight = weight/2.20462;

           System.out.println("the converted weight is "+new_weight+" kg");

        }
        System.out.println("thank you using our codeeeee.. by byy");


     }

     else if(option == 2){
        //height converter

        System.out.println("a. feet -> cm \nb. cm -> feet \nc. inches -> meter \nd. meter -> inches");
        Hopt = scanner.next().charAt(0);

        
        if((Hopt=='a')||(Hopt=='A')){   //feet - cm

           System.out.println("Enter the height in FEET");
           height = scanner.nextDouble();

           new_height = height*30.48;

           System.out.println("the converted height is "+new_height+" cm");

        }

        else if((Hopt=='b')||(Hopt=='B')){   // cm--feet

           System.out.println("Enter the height in CM");
           height = scanner.nextDouble();

           new_height = height/30.48;

           System.out.println("the converted height is "+new_height+" feet");

        }
        else if((Hopt=='c')||(Hopt=='C')){   // inches to metere

           System.out.println("Enter the height in inches");
           height = scanner.nextDouble();

           new_height = height* 0.0254;

           System.out.println("the converted height is "+new_height+" metere");

        }
        else if((Hopt=='d')||(Hopt=='D')){   //metere- inches

           System.out.println("Enter the height in metre");
           height = scanner.nextDouble();
           new_height = height/ 0.0254;

           System.out.println("the converted height is "+new_height+" inches");

        }

        System.out.println("thank you using our codeeeee.. by byy");
        scanner.close();

     }
        




    }
}
