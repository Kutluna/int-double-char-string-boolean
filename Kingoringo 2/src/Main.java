public class Main {

    public static void main(String[] args) {

        /*

        variable

        Primitive
        Reference

        Primitive vs Reference
        ---------    ---------
        int          string
        double       array
        char         object
        boolean

        2 steps to creating a variable
           1. declaration => It is a number
           2. assignment  => What number is it

         */

        int age = 22;
        int year = 2025;
        int quantity = 28;

        System.out.println("I have " + quantity + " pills.");

        double price = 39.5;
        double temperature = 42.5;

        System.out.println( temperature + " celcius degree is current temperature.");

        char grade = 'A';
        char symbol = '=';
        char currency = '£';

        System.out.println(grade);

        boolean isKing = true;
        boolean isDemocrat = false;
        boolean isPatriot = true;

        if(isKing == true){
            System.out.println("He is the king.");
        }
        else{
            System.out.println("He is not the king.");
        }

        String name = "Kutluna";
        String food = "hamburger";
        String car = "Mini Cooper";
        String color = "black";

        boolean forSale = true;

        if (forSale == true){
            System.out.println("The " + color + " " + car + " is available in stocks.");
        }
        else{
            System.out.println("The " + color + car + "is not available in stocks.");
        }

        System.out.println(name + " is the king.");
        System.out.println("Kutluna's favourite food is " + food);
        System.out.println("Kutluna's favorite car is " + car);
        System.out.println("Hello " + name + ", your choice is " + color + " " +car + ".");


























    }
}
