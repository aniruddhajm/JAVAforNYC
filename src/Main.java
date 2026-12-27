import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Data Types:

        // Variable names : Identifier
        // Values assigned : Literals

        // Primitive Data Types:

        // 1 byte = 8-bit

        // Integer:
        // byte: 8-bit
        // byte b = 20;

        // short: 16-bit
        short s = 200;

        // int: 32-bit
        // long: 64-bit

        // Floating point numbers:

        // float:
        float f = 1.5f;

        // double:
        // double d = 1.5;

        // char:
        // Ascii values:
        // 'a' = 97
        // 'A' = 65
        // '0' = 48
        int ch = 'a';

        // System.out.println(ch);
        // for (char i = 1; i < 65536; i++) {
        //     System.out.print(i);
        // }

        // System.out.println(10);
        // System.out.println(0x15A);

        // System.out.println(9/2F);
        // System.out.println(9.0+1);


        // boolean:


        // Non-Primitive Data Types:
        // String is non primitive data type
        // String is a predefined class in Java

        // Type Casting:

        // Implicit type conversion:
        byte c = 10;
        int d = c;
        // System.out.println(d);

        // Explicit type conversion:
        // Narrowing type casting:

        // ex1
        // int n = 90;
        // byte b = (byte) n;
        // System.out.println(b);

        //ex2
        // long l = 130;
        // byte i = (byte) l;
        // System.out.println(i);

        // byte b = 127;
        // b = (byte)(b + 2);
        // System.out.println(b);

        // int String = 90;

//        int cha = 'B';
//        System.out.println(cha);

//        ----------------------------------------------------------------------------------

//        Reading Input:

//        Ex1:
//        Scanner sc1 = new Scanner(System.in);
//        System.out.println("Enter an integer value: ");
//        int a = sc1.nextInt();
//        System.out.println("Integer value = " + a + "\n");

//        Ex2:
//        Scanner sc2 = new Scanner(System.in);
//        System.out.println("Enter an floating point number: ");
//        float fl = sc2.nextFloat();
//        System.out.println("Float point number = " + fl);

//        Ex3:
//          Scanner sc3 = new Scanner(System.in);
//          System.out.println("Enter two integer values: ");
//          int n = sc3.nextInt();
//          int n1 = sc3.nextInt();
//          System.out.println("Two integer values are: " + n + " and " + n1);/

//        Ex4:
//        Take two input numbers:
//        Scanner sc4 = new Scanner(System.in);
//        System.out.print("Enter first number: ");
//        int num1 = sc4.nextInt();
//        System.out.print("Enter second number: ");
//        int num2 = sc4.nextInt();
//        System.out.println("\n" + "Num1 = " + num1 + "\n" + "Num2 = " + num2);

//        Ex5:
//        Input as string:
//        Scanner sc5 = new Scanner(System.in);
//        System.out.println("Enter name: ");
//        String name = sc5.nextLine();
//        System.out.println("Name: " + name);

//        Ex6:
//        Scanner sc6 = new Scanner(System.in);
//        System.out.println("Enter age: ");
//        int age = sc6.nextInt();
//        System.out.println("Age = " + age);

//        sc6.nextLine();

//        System.out.println("Enter name: ");
//        String name = sc6.nextLine();
//        System.out.println("Name = " + name);

//        System.out.println("Hello " + name + " you are " + age + " year old");
    }
}
