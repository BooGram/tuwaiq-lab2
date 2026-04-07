import org.w3c.dom.ls.LSOutput;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();



        /* Question1 : Write program to find all of the longest word in a given dictionary.

         */


//        String[] words = {"cat", "dog", "red","is","am"};
//        int longestWord = 0;
//
//        for (String s : words) {
//            if (s.length() > longestWord) {
//                longestWord = s.length();
//            }
//        }
//
//        for (String word : words) {
//            if (word.length() == longestWord) {
//                System.out.print('\"' + word + '\"' + ", ");
//            }
//        }


        /*
        Question 2:Write program that displays the number of occurrences of an element in the array.

         */


//        int[] array1 = {1, 1, 1, 3, 3, 5};
//        int[] check = {3, 1, 9};
//
//        for (int i = 0; i < check.length; i++) {
//            int count = 0;
//
//            for (int x = 0; x < array1.length; x++) {
//                if (check[i] == array1[x]) {
//                    count++;
//                }
//            }
//            if (count < 2) {
//                System.out.println(check[i] + " occurs " + count + " time");
//            } else System.out.println(check[i] + " occurs " + count + " times");
//        }

        /*
        Question 3:Write a program to find k largest elements in a given array. Elements in the array can be in any order.

         */

//                int[] array1 = {1, 4, 17, 7, 25, 3, 100};
//                int k = 3;
//
//                Arrays.sort(array1);
//
//                ArrayList<Integer> largest = new ArrayList<>();
//                for (int i = array1.length - 1; i >= array1.length - k; i--) {
//                    largest.add(array1[i]);
//                }
//
//                System.out.println( k + "largest elements of the said array are: " + largest);

        /*Question 4:

         */
//        int[] array1 = {5,4,3,2,1};
//        int temp1 = 0;
//        int temp2 = 0;
//        int counter = 1;
//        for (int i = 0; i < array1.length;i++){
//
//            temp1 = array1[i];
//            temp2 = array1[array1.length-counter];
//            array1[i] = temp2;
//            array1[array1.length-counter] = temp1;
//            counter++;
//            if (counter > (array1.length/2)){
//                break;
//            }
//
//
//        }
//        System.out.println("Reversed Array:");
//        System.out.println(Arrays.toString(array1));

        /*Question 5:

         */


//        ArrayList<Integer> array1 = new ArrayList<>();
//        int choice;
//
//        while (true) {
//            System.out.println("Enter your choice:");
//            System.out.println("1. Accept elements of an array");
//            System.out.println("2. Display elements of an array");
//            System.out.println("3. Search the element within array");
//            System.out.println("4. Sort the array");
//            System.out.println("5. Stop");
//
//            choice = input.nextInt();
//            input.nextLine();
//
//            if (choice == 1) {
//                System.out.println("Enter element:");
//                int element = input.nextInt();
//                array1.add(element);
//                System.out.println("element have been updated successfully!");
//
//            } else if (choice == 2) {
//                System.out.println("Display elements:");
//                for (Integer p : array1) {
//                    System.out.print(p);
//                    System.out.print(" ");
//                }
//                System.out.println();
//            } else if (choice == 3) {
//                System.out.println("Enter element to search:");
//                int search = input.nextInt();
//
//                if (array1.contains(search)) {
//                    System.out.println("element " + search + " exists");
//                } else {
//                    System.out.println("Element not exist");
//                }
//
//            } else if (choice == 4) {
//                for (int i = 0; i < array1.size(); i++) {
//                    for (int j = i + 1; j < array1.size(); j++) {
//                        int tmp = 0;
//                        if (array1.get(i) > array1.get(j)) {
//                            tmp = Integer.parseInt(String.valueOf(array1.get(i)));
//                            array1.set(i, array1.get(j));
//                            array1.set(j, Integer.valueOf(String.valueOf(tmp)));
//                        }
//                    }
//                }
//            } else if (choice == 5) {
//                break;
//            } else {
//                System.out.println("Not a valid option");
//
//                System.out.println("----------------------------------");
//            }
//        }

        /*
        Question 6:
         */
//        System.out.println("Enter the minimum value of the range: ");
//        int minimum = input.nextInt();
//        System.out.println("Enter the maximum value of the range: ");
//        int maximum = input.nextInt();
//        System.out.println("Enter the number of random numbers to generate: ");
//        int amount = input.nextInt();
//        System.out.println("numbers within the specified range: ");
//        for (int i = 0; i <amount; i++){
//            int randomNumber = random.nextInt(minimum, maximum+1);
//            System.out.print(randomNumber+" - ");
//        }
        /*
        Question 7:
         */

//        System.out.println("Enter the password: ");
//        String password = input.nextLine();
//        int points = 0;
//        if (password.length() >= 8) {
//            points = points + 3;
//        } else if (password.length() >= 6) {
//            points = points + 2;
//        }
//
//        if (password.matches(".*[^a-zA-Z0-9 ].*")) {
//            points = points + 2;
//        }
//        if (password.matches(".*[a-z].*") && password.matches(".*[A-Z].*")) {
//
//            points = points + 3;
//
//        }
//        if (points >= 8) {
//            System.out.println("Password is strong.");
//        } else if (points >= 5) {
//            System.out.println("Password is moderately strong.");
//
//        } else System.out.println("Password is weak.");

        /*
        Question 8:
         */

//        System.out.println("Enter the number of Fibonacci terms to generate: ");
//        int number = input.nextInt();
//        int f1 = 0;
//        int f2 = 1;
//        System.out.println("Fibonacci sequence with "+number+" terms: ");
//        for (int i = 0; i < number; i++){
//            System.out.println(f1 + " ");
//            int f3 = f1+f2;
//            f1 = f2;
//            f2 = f3;
//        }
    }
}
