package myproject;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Amira", 20, 95.5);
        s1.displayInfo();
        System.out.println("--------------------");

        Calculator calc = new Calculator();
        System.out.println("Sum: " + calc.add(10, 20));
        System.out.println("Factorial of 5: " + calc.factorial(5));
    }
}