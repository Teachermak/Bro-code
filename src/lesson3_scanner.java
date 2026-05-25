import java.util.Scanner;
public class lesson3_scanner   {

    public static void main(String[] args){

            Scanner scanner = new Scanner(System.in);

            System.out.println("Enter your name: ");
            String name = scanner.nextLine();


           System.out.println("Enter your age please: ");
            int age = scanner.nextInt();

          System.out.println("What is your GPA: ");
          double gpa = scanner.nextDouble();

        System.out.println("Are you student? (true/false): ");
        boolean isStudent  = scanner.nextBoolean();

            System.out.println("heloo " + name);
            System.out.println("Wow! You have"+ " " +age+ " " +"years old" );
            System.out.println("Your GPA is: " + gpa);
        System.out.println("Student: " + isStudent);






            scanner.close();

    }

}
