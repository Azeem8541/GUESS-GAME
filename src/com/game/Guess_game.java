package com.game;

import java.util.Random;
import java.util.Scanner;

class Game{

    private int number;
    private int noOfGuesses;

    public Game(){
        Random rand = new Random();
        this.number = rand.nextInt(100)+1;
        this.noOfGuesses = 0;
    }

    public int takeUserInput(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Guess the Number");
        return scanner.nextInt();
    }

    public boolean isCorrectNumber(int guessedNumber){
        noOfGuesses++;
        if(guessedNumber == number){
            System.out.println("Congratulation..! you guess number in = "+noOfGuesses);
            return true;
        }
        else if (guessedNumber < number){
            System.out.println("Too low..");
        }
        else{
            System.out.println("Too high..");
        }
        return false;
    }

    public int getNoOfGuesses(){
        return noOfGuesses;
    }

    public void setNoOfGuesses(){
        this.noOfGuesses = noOfGuesses;
    }
}
public class Guess_game {
    public static void main(String[] args) {

        Game game = new Game();
        boolean hasCorrectly = false;

        while (!hasCorrectly){
            int guessedNumber = game.takeUserInput();
            hasCorrectly = game.isCorrectNumber(guessedNumber);
        }
    }
}

/*
        QUICK QUIZ......??
        Create a class game, Which allows a user to pay "Guess the number"
        game once. Game should have the following methods:
        1. Constructor to generate the random number
        2. takeUserInput() to take a user input of Number
        3. isCorrectNumber() to detect whether the number entered by the user is true
        4. getter and setter for noOfGuesses
        use properties such as noOfGuesses(int), etc to get this task done!
        */
