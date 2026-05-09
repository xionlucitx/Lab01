public class Lab01 {

    public static void main(String[] args) {
        // 1

        System.out.println("Hello, my name is Alex.");
        System.out.println("My favorite color is blue.");
        System.out.println("The current year is 2025.");

        // 2

        /*
         * Multi-line comment
         * 
         */

        // Single-line comment

        // 3

        int age = 20;
        double height = 1.75;
        char favoriteLetter = 'A';
        boolean likesProgramming = true;
        System.out.println("I am " + age + " years old.");
        System.out.println("My height is " + height + " meters.");
        System.out.println("My favorite letter is " + favoriteLetter + ".");
        System.out.println("Do I like programming? " + likesProgramming);

        // 4

        final double PI = 3.14159;
        int radius = 5;

        double area = PI * radius * radius;

        System.out.println("The area of a circle with radius 5 is " + area);

        // 5

        String firstName = "Robert";
        long cityPopulation = 1500000L;
        double temperatureCelsius = 23.5;
        boolean isStudent = true;

        System.out.println("The person's name is " + firstName + ".");
        System.out.println("The population of the city is " + cityPopulation + ".");
        System.out.println("The temperature is " + temperatureCelsius + " degrees Celsius.");
        System.out.println("Is the person a student? " + isStudent);
    }
}