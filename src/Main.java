// 1

//void main() {
//    int[] b = new int[12];
//
//    for (int i = 0; i < b.length; i++) {
//        b[i] = i + 5;
//    }
//
//    for (int i = 0; i < b.length; i++) {
//        System.out.println(b[i]);
//    }
//}


//2

//void main() {
//    int[] b = new int[12];
//
//    int sum = 0;
//    int product = 1;
//
//    for (int i = 0; i < b.length; i++) {
//        b[i] = i + 1;
//
//        sum = sum + b[i];
//        product = product * b[i];
//    }
//
//    double average = (double) sum / b.length;
//
//    System.out.println("ჯამი: " + sum);
//    System.out.println("ნამრავლი: " + product);
//    System.out.println("საშუალო: " + average);
//}


// 3

//import java.util.Random;
//
//void main() {
//    Random random = new Random();
//
//    int[] b = new int[20];
//
//    for (int i = 0; i < b.length; i++) {
//        b[i] = random.nextInt(21);
//        System.out.print(b[i] + " ");
//    }
//
//    int max = b[0];
//    int min = b[0];
//
//    for (int i = 0; i < b.length; i++) {
//
//        if (b[i] > max) {
//            max = b[i];
//        }
//
//        if (b[i] < min) {
//            min = b[i];
//        }
//    }
//
//    System.out.println("\nმაქსიმუმი: " + max);
//    System.out.println("მინიმუმი: " + min);
//}


// 4

//void main() {
//    int[] b = new int[15];
//
//    for (int i = 0; i < b.length; i++) {
//        b[i] = i + 1;
//    }
//
//    for (int i = 0; i < b.length; i++) {
//        System.out.print(b[i] + " ");
//    }
//}


// 5

//void main() {
//    int[] b = new int[15];
//
//    int sum = 0;
//    long product = 1;
//
//    for (int i = 0; i < b.length; i++) {
//        b[i] = i + 1;
//
//        sum = sum + b[i];
//        product = product * b[i];
//    }
//
//    double average = (double) sum / b.length;
//
//    System.out.println("ჯამი: " + sum);
//    System.out.println("ნამრავლი: " + product);
//    System.out.println("საშუალო: " + average);
//}


// 6

//import java.util.Scanner;
//
//void main() {
//    Scanner sc = new Scanner(System.in);
//
//    int[] b = {2, 5, 8, 10, 15, 20};
//
//    System.out.print("შეიყვანე რიცხვი: ");
//    int x = sc.nextInt();
//
//    boolean found = false;
//
//    for (int i = 0; i < b.length; i++) {
//        if (b[i] == x) {
//            found = true;
//        }
//    }
//
//    if (found) {
//        System.out.println("რიცხვი მოიძებნა");
//    } else {
//        System.out.println("რიცხვი არ მოიძებნა");
//    }
//}


// 7

//import java.util.Scanner;
//
//void main() {
//    Scanner sc = new Scanner(System.in);
//
//    int[] b = {2, 4, 6, 8, 10};
//
//    for (int i = 0; i < b.length; i++) {
//        System.out.print(b[i] + " ");
//    }
//
//    System.out.println("\nშეიყვანე ახალი რიცხვი:");
//    int x = sc.nextInt();
//
//    int[] newB = new int[b.length + 1];
//
//    newB[0] = x;
//
//    for (int i = 0; i < b.length; i++) {
//        newB[i + 1] = b[i];
//    }
//
//    for (int i = 0; i < newB.length; i++) {
//        System.out.print(newB[i] + " ");
//    }
//}


// 8

//void main() {
//    int[] b = {3, 4, 5, 7, 9};
//
//    int x = 8;
//
//    for (int i = 0; i < b.length; i++) {
//        for (int j = i + 1; j < b.length; j++) {
//
//            if (b[i] + b[j] == x) {
//                System.out.println(b[i] + " + " + b[j] + " = " + x);
//            }
//        }
//    }
//}


//9

//import java.util.Scanner;
//
//void main() {
//    Scanner sc = new Scanner(System.in);
//
//    int[] b = {2, 4, 6, 8, 10};
//
//    for (int i = 0; i < b.length; i++) {
//        System.out.print(b[i] + " ");
//    }
//
//    System.out.println("\nრომელი რიცხვის წაშლა გსურს?");
//    int x = sc.nextInt();
//
//    int count = 0;
//
//    for (int i = 0; i < b.length; i++) {
//        if (b[i] != x) {
//            count++;
//        }
//    }
//
//    int[] newB = new int[count];
//
//    int j = 0;
//
//    for (int i = 0; i < b.length; i++) {
//        if (b[i] != x) {
//            newB[j] = b[i];
//            j++;
//        }
//    }
//
//    for (int i = 0; i < newB.length; i++) {
//        System.out.print(newB[i] + " ");
//    }
//}

// 10

import java.util.Scanner;

void main() {
    Scanner sc = new Scanner(System.in);

    int[] b = {2, 4, 6, 8, 10};

    while (true) {

        for (int i = 0; i < b.length; i++) {
            System.out.print(b[i] + " ");
        }

        System.out.print("\nშეიყვანე რიცხვი გასანულებლად: ");
        int x = sc.nextInt();

        for (int i = 0; i < b.length; i++) {
            if (b[i] == x) {
                b[i] = 0;
            }
        }

        boolean allZero = true;

        for (int i = 0; i < b.length; i++) {
            if (b[i] != 0) {
                allZero = false;
            }
        }

        if (allZero) {
            System.out.println("ყველა ელემენტი განულებულია!");
            break;
        }
    }
}
