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

//        Ex7:
//        We get a InputMismatchException" error when input is 128
//        ie., out of range.

//        Scanner sc7 = new Scanner(System.in);
//        int a1 = sc7.nextByte();
//        System.out.println(a1);

//        Sum of two integers:
//        int sum;
//        Scanner s1 = new Scanner(System.in);
//        int a = s1.nextInt();
//        int b = s1.nextInt();
//        sum = a + b;
//        System.out.println(sum);

//        Greet the user:
//        Scanner s2 = new Scanner(System.in);
//        String name = s2.next();
//        int age = s2.nextInt();
//        System.out.println("Hello " + name + " you are " + age + " years old.");

//        Swap two numbers with temp variable:
//        Scanner s = new Scanner(System.in);
//        int a = s.nextInt();
//        int b = s.nextInt();
//        int temp = a;
//        a = b;
//        b = temp;
//        System.out.println(a);
//        System.out.println(b);

//        Swap two numbers without third variable:
//        Scanner s = new Scanner(System.in);
//
//                int a = s.nextInt();
//                int b = s.nextInt();
//
//                a = a + b; // a = 30
//                b = a - b;
//                a = a - b;
//
//                System.out.println(a);
//                System.out.println(b);

//            Operators:

//                int o = 100;
//                int p = 20;

//          Arithmetic Operators
//            System.out.println(o + p); // 120
//            System.out.println(o - p); // 80
//            System.out.println(o * p); // 2000
//            System.out.println(o / p);// 5
//            System.out.println(o % p); // 0

//        Post and pre Increment:
//        int q = 1;
//        int r = 2;

//        System.out.println(r--);
//        System.out.println(r);

//        Ex1:well welll donee
//        int x = 1, y = 2;
//        int z = x++ + ++x + --y + y--;
//        System.out.println(z);
//        System.out.println(x);
//        System.out.println(y);

//        ex2:
//        int ch1 = 'a';
//        System.out.println(ch1--);

//            **ex3**:
//        int u = 1, v = 2;
//        int w = u+++v;
//        System.out.println(w); // 3

//        MCQ:
//        int x = 0;
//        System.out.println(x += 1);

//        MCQ:
//        int a = 2;
//        int b = 3;
//        boolean result = (a++ < b) && (b++ > a);
//        System.out.println(result);
//        System.out.println(a);
//        System.out.println(b);

//        int in = 123;
//        System.out.println(in / 10);
//        System.out.println(in % 10);

//        Relational Operators:
//        System.out.println(10 == 10);

//        Logical Operators:
//        Bitwise Operators:
//        System.out.println(5 & 3);
//        System.out.println(4 | 5);
//        System.out.println(4 ^ 5);

//        Bitwise not (~):
//        byte a = 5;
//        System.out.println(~a);

//        Left shift (<<):
//        System.out.println(5 << 1); // 10

//        Right shift (<<):
//        System.out.println(5 >> 1);

        // Short-hand Operator:

//        Math API:
//        System.out.println(Math.max(5,4));
//        System.out.println(Math.min(5,4));
//        System.out.println(Math.abs(5));
//        System.out.println(Math.floor(5.7));
//        System.out.println(Math.ceil(5.1));
//        System.out.println(Math.round(5.49));
//        System.out.println(Math.pow(2,3));
//        System.out.println(Math.sqrt(27));
//        System.out.println(Math.cbrt(27));
//____________________________________________________________
//        Control Flow Statements:

//        The following is my logic:
//        String gender;
//        System.out.println("Enter M/F");
//        Scanner s1 = new Scanner(System.in);
//        String gen = s1.next();
//        gender = gen;
//        if (gender.equals("M")) {
//            System.out.println("Good morning Sir");
//        }else if (gender.equals("F")){
//            System.out.println("Good morning Ma'am");
//        }else {
//            System.out.println("Chakka h kya");
//        }
//        The .equals() method is not yet taught to me by any instructor but chatGPT or one can say I researched a bit.

//        Let us now start following what our lecture says
//        if (10>5)
//            System.out.println("huihui - 1");
//        if (20>10)
//            System.out.println("huihui - 2");
//        if (50>10)
//            System.out.println("huihui - 3");
//        else
//            System.out.println("no one is true");


//        Maximum of two:
//        int a = 100, b = 90;
//
//        if(a > b) {
//            System.out.println(a + " is max");
//        }else {
//            System.out.println(b + " is max");
//        }

//        Number is even or odd:
//        System.out.println("Enter a number n: ");
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        if (n % 2 == 0) {
//            System.out.println(n + " is even");
//        } else {
//            System.out.println(n + " is odd");
//        }

//        Weekday by week number:
//        for (int i = 1; i <= 8; i++) {
//            System.out.println("Enter a weekday number: ");
//            Scanner sc = new Scanner(System.in);
//            int wNum = sc.nextInt();
//
//            if (wNum == 1)
//                System.out.println("Sunday");
//            else if (wNum == 2)
//                System.out.println("Monday");
//            else if (wNum == 3)
//                System.out.println("Tuesday");
//            else if (wNum == 4)
//                System.out.println("Wednesday");
//            else if (wNum == 5)
//                System.out.println("Thursday");
//            else if (wNum == 6)
//                System.out.println("Friday");
//            else if (wNum == 7)
//                System.out.println("Saturday");
//            else
//                System.out.println("Invalid weekday");
//            System.out.println("Out of for loop");
//        }

//        Year is a leap year or not:

//        centuryYear

//        Scanner y = new Scanner(System.in);
//        System.out.println("Enter year: ");
//        int year = y.nextInt();
//        boolean centuryYear;

//        % - last digit milto
//        / - last digit delete hoto
//        if (year % 100 == 0 ) {
//            if (year % 400 == 0) {
//                System.out.println("Leap year");
//            }else {
//                System.out.println("Not a leap year");
//            }
//        } else {
//            if (year % 4 == 0) {
//                System.out.println("Leap year");
//            }else {
//                System.out.println("Not a leap year");
//            }
//        }

        // 1-1-2027 Friday wohuh!

        // Shopping Discount:

//        Scanner shopDis = new Scanner(System.in);
//        System.out.println("Enter total bill: ");
//        int amt = shopDis.nextInt();
//        double dis = 0;
//
//        if (amt > 0 && amt <= 5000)
//            dis = 0;
//        else if (amt > 5000 && amt <= 7000)
//            dis = 0.05;
//        else if (amt > 7000 && amt <= 9000)
//            dis = 0.1;
//        else if (amt > 9000)
//            dis = 0.2;
//        else
//            System.out.println("Discount can not be said.");
//
//        double discountedAmt = amt * dis;
//        double bill = amt - discountedAmt;
//
//        if (!(amt < 0))
//            System.out.println(bill);

    }
}
