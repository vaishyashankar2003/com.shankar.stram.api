package com.shankar.stram.api;
import java.util.*;
import java.util.stream.*;

public class StreamWithArray {
    public static void main(String[] args) {

        // Q1) Remove Negative Numbers
        Integer[] numbers1 = {-10, -5, 0, 5, 10, 15, -20};
        List<Integer> positive = Arrays.stream(numbers1)
                .filter(n -> n > 0)
                .collect(Collectors.toList());
        System.out.println("Positive Numbers: " + positive);

        // Q2) Names containing 'a'
        String[] names1 = {"Rahul", "Raj", "Arnav", "Scott", "Smith"};
        List<String> withA = Arrays.stream(names1)
                .filter(name -> name.toLowerCase().contains("a"))
                .collect(Collectors.toList());
        System.out.println("Names Containing 'A' or 'a': " + withA);

        // Q3) Prime Numbers
        Integer[] numbers2 = {2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
        List<Integer> primes = Arrays.stream(numbers2)
                .filter(StreamWithArray::isPrime)
                .collect(Collectors.toList());
        System.out.println("Prime Numbers: " + primes);
        

        // Q4) Names length > 3
        String[] words1 = {"Raj", "Rohit", "Smirti", "Richa", "Sky"};
        List<String> longNames = Arrays.stream(words1)
                .filter(w -> w.length() > 3)
                .collect(Collectors.toList());
        System.out.println("Names with length > 3: " + longNames);

        // Q5) Unique Numbers
        Integer[] numbers3 = {1, 2, 3, 4, 5, 2, 3, 6, 7, 8, 4};
        List<Integer> unique = Arrays.stream(numbers3)
                .distinct()
                .collect(Collectors.toList());
        System.out.println("Unique Numbers: " + unique);

        // Q6) Palindrome Words
        String[] words2 = {"madam", "hello", "racecar", "java", "level", "world"};
        List<String> palindromes = Arrays.stream(words2)
                .filter(StreamWithArray::isPalindrome)
                .collect(Collectors.toList());
        System.out.println("Palindrome Words: " + palindromes);

        // Q7) Convert Integer Array to String
        Integer[] numbers4 = {10, 20, 30, 40, 50};
        List<String> numberStrings = Arrays.stream(numbers4)
                .map(n -> "Number: " + n)
                .collect(Collectors.toList());
        System.out.println("Converted Strings: " + numberStrings);

        // Q8) Convert names to uppercase
        String[] names2 = {"Virat", "Sanju", "Rohit", "Bumrah"};
        List<String> upper = Arrays.stream(names2)
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("Uppercase Names: " + upper);

        // Q9) Boolean -> Yes/No
        Boolean[] flags = {true, false, true, false, true};
        List<String> yesNo = Arrays.stream(flags)
                .map(b -> b ? "Yes" : "No")
                .collect(Collectors.toList());
        System.out.println("Yes/No Values: " + yesNo);

        // Q10) First Letter of Each Word
        String[] names3 = {"James", "Aryan", "Vibha", "Aniket"};
        List<String> firstLetters = Arrays.stream(names3)
                .map(name -> name.substring(0, 1))
                .collect(Collectors.toList());
        System.out.println("First Letters: " + firstLetters);
    }

//    // Helper method: check prime
    private static boolean isPrime(int n) {
        if (n <= 1) return false;
        return IntStream.rangeClosed(2, (int) Math.sqrt(n))
                .allMatch(i -> n % i != 0);
    }

    // Helper method: check palindrome
    private static boolean isPalindrome(String word) {
        return new StringBuilder(word).reverse().toString().equals(word);
    }
}

//
//Array Logical Question using Stream API :
//-----------------------------------------
//
//Q1) WAP to remove Negative Numbers from an Integer Array.
//
//    Integer[] numbers = {-10, -5, 0, 5, 10, 15, -20};
//   
//    Output : Positive Numbers: [5, 10, 15]
//------------------------------------------------------------------------
//Q2) WAP to print all the names from String array which contains 
//    letter 'a' in the name.
//
//    String[] names = {"Rahul", "Raj", "Arnav", "Scott", "Smith"};
//    Output : Names Containing 'A' or 'a' : [Rahul, Raj, Arnav]
//
//------------------------------------------------------------------------
//Q3) WAP to print all the Prime Numbers from an Integer Array.
//
//    Integer[] numbers = {2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
//
//    Output : Prime Numbers: [2, 3, 5, 7, 11]
//
//------------------------------------------------------------------------
//Q4) WAP to print all the names from String array where the length of the 
//    name must be greater than 3.
//
//    String[] words = {"Raj", "Rohit", "Smirti", "Richa", "Sky"};
//    Output : [Rohit, Smirti, Richa]
//------------------------------------------------------------------------
//Q5) WAP to print all the unique numbers from the Array.
//
//    Integer[] numbers = {1, 2, 3, 4, 5, 2, 3, 6, 7, 8, 4};
//    Output : Unique Numbers: [1, 2, 3, 4, 5, 6, 7, 8]
//
//------------------------------------------------------------------------
//Q6) WAP to filter Palindrome Words from an Array.
//
//String[] words = {"madam", "hello", "racecar", "java", "level", "world"};
//
//Output : Palindrome Words: [madam, racecar, level]
//
//------------------------------------------------------------------------
//Q7) WAP to convert Integer Array to String Representation
//
//    Integer[] numbers = {10, 20, 30, 40, 50};
//    Converted Strings: [Number: 10, Number: 20, Number: 30, Number: 40, Number: 50]
//
//------------------------------------------------------------------------
//Q8) WAP to convert all the names of String array into uppercase 
//
//    String[] names = {"Virat", "Sanju", "Rohit", "Bumrah"};
//
//    Output : [VIRAT, SANJU, ROHIT, BUMRAH]
//
// ------------------------------------------------------------------------
//Q9) WAP to convert boolean value to "Yes" or "No"
//
//    Boolean[] flags = {true, false, true, false, true};
//
//    Yes/No Values: [Yes, No, Yes, No, Yes]
//
// ------------------------------------------------------------------------
//Q10) WAP to extract First Letter of Each Word from String Array
//
//      String []names = {"James", "Aryan", "Vibha", "Aniket"};
//
//      First Letters: [J, A, V, A]

