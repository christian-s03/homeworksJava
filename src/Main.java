import java.util.Scanner;

public class Main {
    // Task 1
    public static void sayHello(String name) {
        System.out.println("Hello " + name);
    }

    // Task 2
    public static void add(int a, int b) {
        System.out.println(a + b);
    }

    // Task 3
    public static void compare(int a, int b) {
        if (a > b) {
            System.out.println("Bigger number is " + a);
        } else if (a < b) {
            System.out.println("Bigger number is " + b);
        } else {
            System.out.println("Same numbers");
        }
    }

    // Task 4
    public static void ifEven(int number) {
        if (number % 2 == 0) {
            System.out.println("Number is even");
        } else {
            System.out.println("Number is odd");
        }
    }

    // Task 5
    public static void average(double a, double b, double c) {
        double avr = a + b + c;
        System.out.println("Average is " + avr / 3);
    }

    // Task 6
    public static void ageCategory(int age) {
        if (age < 12) {
            System.out.println("Kid");
        } else if (age <= 17) {
            System.out.println("Teenager");
        } else if (age <= 64) {
            System.out.println("Adult");
        } else {
            System.out.println("Senior");
        }
    }

    // Task 7
    public static void changeX(int x) {
        x = 10;
        System.out.println("Number in changeX is " + x);
    }

    // Task 8
    public static void silnia(int x) {
        int result = 1;
        for (int i = 1; i <= x; i++) {
            result *= i;
        }
        System.out.println(result);
    }

    // Task 9
    public static int silniaRec(int x) {
        if (x == 0 || x == 1) {
            return 1;
        }
        return x * silniaRec(x - 1);
    }

    // Task 10
    public static void sumArray(int[] a) {
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
        }
        System.out.println(sum);
    }

    // Task 11
    public static void maxArray(int[] a) {
        int max = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }
        System.out.println(max);
    }

    // Task 12
    public static void ifFirst(int a) {
        if (a < 2) {
            System.out.println("It's not first");
            return;
        }
        for (int i = 2; i <= Math.sqrt(a); i++) {
            if (a % i == 0) {
                System.out.println("It's not first");
                return;
            }
        }
        System.out.println("It is first number");
    }

    // Task 13
    public static void reverseArray(int[] tab) {
        for (int i = tab.length - 1; i >= 0; i--) {
            System.out.print(tab[i] + " ");
        }
        System.out.println();
    }

    // Task 14
    public static void merge(int[] tab1, int[] tab2) {
        int[] result = new int[tab1.length + tab2.length];
        for (int i = 0; i < tab1.length; i++) {
            result[i] = tab1[i];
        }
        for (int i = 0; i < tab2.length; i++) {
            result[tab1.length + i] = tab2[i];
        }
        System.out.println("Merged array is: ");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i]);
            if (i < result.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    // Task 15
    public static void sumLoop(int a) {
        int sum = 0;
        for (int i = 0; i <= a; i++) {
            sum += i;
        }
        System.out.println(sum);
    }

    // Task 16 ***
    public static int sumLoopRec(int a) {
        if (a == 0) {
            return 0;
        }
        return (a % 10) + sumLoopRec(a / 10);
    }

    // Task 17
    public static void nwdIter(int a, int b) {
        while (a != b) {
            if (a > b) {
                a = a - b;
            } else {
                b = b - a;
            }
        }
        System.out.println("NWD: " + a);
    }

    // Task 18 ***
    public static int nwdRec(int a, int b) {
        if (b == 0) {
            return a;
        }
        return nwdRec(b, a % b);
    }

    // Task 19
    public static void menu() {
        System.out.println("1 - Add");
        System.out.println("2 - Subtract");
        System.out.println("3 - Multiply");
        System.out.println("0 - Exit");
        System.out.println("Choose an option: ");
    }

    public static void doAdd(int a, int b) {
        System.out.println("Result: " + (a + b));
    }

    public static void doSubtract(int a, int b) {
        System.out.println("Result: " + (a - b));
    }

    public static void doMultiply(int a, int b) {
        System.out.println("Result: " + (a * b));
    }

    public static void main(String[] args) {

        // Task 1
        sayHello("Christian");
        sayHello("Janek");
        sayHello("Julia");

        // Task 2
//        add(4, 13);
//        add(12, 33);
//        add(22, 9);

        // Task 3
//        compare(12, 22);
//        compare(313, 43);
//        compare(22, 22);

        // Task 4
//        ifEven(4);
//        ifEven(5);
//        ifEven(0);

        // Task 5
//        average(30.5, 14.5, 20.0);
//        average(1.4, 3.5, 12.2);

        // Task 6
//        ageCategory(22);
//        ageCategory(99);
//        ageCategory(2);

        // Task 7
//        int x = 5;
//        System.out.println("Number before is " + x);
//        changeX(x);
//        System.out.println("Number after is " + x);

        // Task 8
//        silnia(5);
//        silnia(3);
//        silnia(7);

        // Task 9
//        int number = 5;
//        int result = silniaRec(number);
//        System.out.println("Silnia Rec: " + result);

        // Task 10
//        int[] array = {11, 2, 23, 74, 15}; // 125
//        sumArray(array);

        // Task 11
//        int[] array = {11, 2, 23, 74, 15};
//        maxArray(array);

        // Task 12
//        int a = 3;
//        ifFirst(a);

        // Task 13
//        int[] tab = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//        reverseArray(tab);

        // Task 14
//        int[] tab1 = {1, 2, 3, 4, 5, 6, 7, 8, 9};
//        int[] tab2 = {10, 11, 12, 13, 14, 15, 16, 17};
//        merge(tab1, tab2);

        // Task 15
//        sumLoop(3);
//        sumLoop(10);
//        sumLoop(15);

        // Task 16
//        int number = 99;
//        int sum = sumLoopRec(number);
//        System.out.println(sum);

        // Task 17
//        int a = 24;
//        int b = 16;
//        nwdIter(a, b);

        // Task 18
//        int a = 36;
//        int b = 27;
//        System.out.println("NWD: " + nwdRec(a, b));

        // Task 19
//        Scanner sc = new Scanner(System.in);
//        int choice;
//
//        do {
//            menu();
//            choice = sc.nextInt();
//
//            if (choice == 0) {
//                System.out.println("Calculator ends");
//                break;
//            }
//
//            System.out.println("Give first number: ");
//            int a = sc.nextInt();
//            System.out.println("Give second number: ");
//            int b = sc.nextInt();
//
//            switch (choice) {
//                case 1:
//                    doAdd(a, b);
//                    break;
//                case 2:
//                    doSubtract(a, b);
//                    break;
//                case 3:
//                    doMultiply(a, b);
//                    break;
//                default:
//                    System.out.println("Invalid choice");
//            }
//            System.out.println();
//        }while (choice != 0);
    }
}
