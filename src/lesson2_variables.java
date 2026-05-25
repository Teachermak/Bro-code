public class lesson2_variables {

    public static void main(String[] args){
       // ❎Variable = a reusable container for a value
        //              a variable behaves as if it was the value it contains


        // 🟥 Primitive = simple value stored directly in memory (stack)
        // 🟦 Reference = memory address (stack) that points to the (heap)

        // 🟥 Primitive vs 🟦 Reference
        //     -------         -------
        //    int              string
        //    double           array
        //    char             object
        //    boolean

        //  2 Steps to creating a variable
        //  ------------------------------
        //  1. declaration
        //  2. assignment

        int age = 20;
        int year = 2026;
        int quantity = 1;

        double cash = 1000.12;
        double gpa = 4.5;
        double temperature = 29.0;

        char grade = 'A';
        char symbol = '!';
        char currency = '$';

        boolean student = true;
        boolean forSale = false;
        boolean isOnline = false;

       // if (isOnline){
         //   System.out.println("you are online");
        //}
        //else {
          //  System.out.println("you are offline");
        //}

        String name = "Juma";
        String food = "Chocolate";
        String car = "Range rover";
        String email = "test234@gamil.com";


        if (student){
            System.out.println("There is a " + car +" " + "belonged to " + name );
        }
        else{
            System.out.println("There is no " + car + " " + "belonged to " +name);
        }





        //





    }
}
