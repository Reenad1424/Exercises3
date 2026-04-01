package org.example;

import java.util.Random;
import java.util.Scanner;
import java.util.SortedMap;

public class Main {
    static void main() {
        //Q1

        System.out.println("Q1 Print Fizz for multiplay 3 and Buzz multiplay 5 and FizzBuzz for both");

        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            }
        }

        //Q2 revers the words from user input
        System.out.println("\nQ2 Print Revers of The word");

        Scanner revers_word = new Scanner(System.in);
        System.out.println("Enter your words ");
        String word = revers_word.nextLine();
        String reversed = " ";

        for (int i = word.length() - 1; i >= 0; i--) {
            reversed = reversed + word.charAt(i);
        }
        System.out.println("The words after reversed : " + reversed);

        //Q3
        System.out.println("\nQ3 print Factorial of the Number");

        Scanner fact = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int number = fact.nextInt();
        int factorial = 1;

        for (int i = 1; i <= number; i++) {
            factorial = factorial * i;
        }
        System.out.println("The number Factorial is :" + factorial);


        //Q4
        System.out.println("\nQ4 Print the value of one number raised to the power of another");

        Scanner raised = new Scanner(System.in);
        System.out.println("Enter the base number");
        int base_num = raised.nextInt();
        System.out.println("Enter the power number");
        int power_num = raised.nextInt();

        int result = 1;
        for (int i = 1; i <= power_num; i++) {
            result = result * base_num;
        }
        System.out.println(base_num + " raised to the power of " + power_num + " is: " + result);

        //Q5
        System.out.println("\nQ5 Print Sum of odd number and sum of even number from user input");

        Scanner sum_odd_even = new Scanner(System.in);
        System.out.println("Enter the first number");
        int number1 = sum_odd_even.nextInt();
        System.out.println("Enter the last number");
        int number2 = sum_odd_even.nextInt();
        int sum_odd = 0;
        int sum_even = 0;

        for (int i = number1; i <= number2; i++) {

            if (i % 2 == 0)
                sum_even = sum_even + i;
            else
                sum_odd = sum_odd + i;
        }
        System.out.println("the sum of odd : " + sum_odd);
        System.out.println("the sum of odd : " + sum_even);


        //Q6
        System.out.println("\nQ6 Select what if the number is prime or not");

        Scanner prime = new Scanner(System.in);
        System.out.println("Enter a positive integer: ");
        int num = prime.nextInt();
        boolean isPrime = true;

        if (num <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i <= num/2; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }
        if (isPrime) {
            System.out.println(num + " is a prime number.");
        } else {
            System.out.println(num + " is not a prime number.");
        }


        //Q7
        System.out.println("\nQ7 Print The heading of 4 week with the 7 days ");

        for (int i = 1; i <= 4; i++) {
            System.out.println("week" + i);
            for (int n = 1; n <= 7; n++)
                System.out.println("day" + n);
        }

        //Q8
        System.out.println("\nQ8 Select what if the word is palindrome or not");

        Scanner same_num = new Scanner(System.in);
        System.out.println("Enter your word ");
        String palindrome = same_num.nextLine();
        int first = 0;
        int end = palindrome.length() - 1;
        boolean isPalindrome = true;

        while(first < end) {
            if(palindrome.charAt(first) != palindrome.charAt(end)) {
                isPalindrome = false;
                break;
            }
            first++;
            end--;
        }
        if (isPalindrome) {
            System.out.println("The word is a Palindrome");
        } else {
            System.out.println("The word is NOT a Palindrome");
        }

    }}













