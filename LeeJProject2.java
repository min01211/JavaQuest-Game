/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package leejproject2;

/**
 *
 * @author s533566
 */
import java.util.*;
public class LeeJProject2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //make a player status to empty
        Player player1 = null;
        Scanner sc = new Scanner(System.in);
        //set score and health
        int score = 0;
        int healthpoint = 10;        
        //welcome logo
        Welcome(player1);
        //choosing character
        System.out.println("Choose a character...");
        System.out.println("{k}Knight || {h}Healer || {w}Wizard || {t}Thief");
        String character = sc.next();
        //make a case for choosing character
        int choose = 0;
        while ( choose != 1){
            if (character.equals("k")){
                player1 = new Knight (healthpoint, score);
                System.out.println("Welcome, Knight!");
                choose = 1;
            }
            else if (character.equals("h")){
                player1 = new Healer(healthpoint, score);
                System.out.println("Welcome, Healer!");
                choose = 1;
            }
            else if (character.equals("w")){
            player1 = new Wizard(healthpoint, score);
                System.out.println("Welcome, Wizard");
                choose = 1;
        }
            else if (character.equals("t")){
            player1 = new Thief(healthpoint, score);
                System.out.println("Welcome, Thief");
                choose = 1;
            }
            //if not choose anything, program choose Knight automatically
            else {
                player1 = new Knight (healthpoint, score);
                System.out.println("OK, I'll choose. Welcome Knight!");
                choose = 1;
            }
    }    
    Move(player1);
    System.out.println("Thanks for playing!");
    }
    //method to welcome
    public static void Welcome(Player player1){
        System.out.println("Welcome to JavaQuest!");
        System.out.println("Stay alive and increase your score!");
        System.out.println("");
    }        
    //make a case for moving accident
    public static void Move(Player player1){
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        int i = 1;
        do{
            //case for healpoint is 0
            if(player1.Health() == 0){
                System.out.println("Sorry, you ran out of health!");
                System.out.println("*****************************************");
                System.out.println("*****************************************");
                System.out.println("The game has come to an end! Your final stats:");
                player1.Status();
                break;
            }
            System.out.println("");
            System.out.println("What would you like to do?");
            System.out.println("{?}Status Report || {n}{s}{e}{w} Move 1 Space North, South, East, or West || {q}Quit");
            String go = sc.next();
            //set moving direction
            if(go.equals("n")){
                int num = r.nextInt(10);//0123456789
                //chooses a foe/attack scenario 20% of the time
                if(num < 3){
                    Monster(player1);
                }
                else{
                    NormalSituation(player1);
                }
            }
            else if(go.equals("s")){
                int num = r.nextInt(10);
                if(num < 3){
                    Monster(player1);
                }
                else{
                    NormalSituation(player1);
                }
            }
            else if(go.equals("w")){
                int num = r.nextInt(10);
                if(num < 3){
                    Monster(player1);
                }
                else{
                    NormalSituation(player1);
                }
            }
            else if(go.equals("e")){
                int num = r.nextInt(10);
                if(num < 3){
                    Monster(player1);
                }
                else{
                    NormalSituation(player1);
                }
            }
            //To quit
            else if(go.equals("q")){
                System.out.println("*****************************************");
                System.out.println("*****************************************");
                System.out.println("The game has come to an end! Your final stats:");
                player1.Status();
                break;
            }
            //if type ?
            else if(go.equals("?")){
                player1.Status();
            }
            //if type other thing
            else{
                System.out.println("Not a valid choice. Try again.");
            }
        }
        while(i != 0);
    }
    //set a situation that not encountered by monsters
    public static void NormalSituation(Player player1){
        Random r = new Random();
        //score increases when you move
        player1.ScoreIncreasing();
        System.out.println("**********************");
        int event = r.nextInt(12);//01234567891011
        
        if(event < 3){
            System.out.println("Nothing here...");
        }
        else if(event < 6){
            System.out.println("Nice trees around here...");
        }
        else if(event < 9){
            System.out.println("Interesting cottage there...");
        }
        else{
            System.out.println("Potty break...");
        }
        System.out.println("**********************");
    }
    //set a situation that encountered by monsters
    public static void Monster(Player player1){
        Random rd = new Random();
        int mon = rd.nextInt(9);//012345678
        if(mon < 3){
            System.out.println("Oh no! You are being attacked by a bandit!");
        }
        else if(mon < 6){
            System.out.println("Oh no! You are being attacked by a zombie!");
        }
        else {
            System.out.println("Oh no! You are being attacked by a lobbyist!");
        }
        //move on to behavior of player
        Behavior(player1);
    }
    //handle when player faces a enermy
    public static void Behavior(Player player1){
        Scanner sc = new Scanner(System.in);
        System.out.println("How would you like to handle this?");
        System.out.println("{s}Special Move || {r}Run!");
        String handle = sc.next();
        if(handle.equals("r")){
            //move on to run
            running(player1);
        }
        else{
            //move on to fight
            fight(player1);
        }
    }
    //case for running
    public static void running(Player player1){
        Random r = new Random();
        //decides that “running” from a battle is successful 50% of the time,
        int run = r.nextInt(10);//0123456789
        if(run < 5){
            System.out.println("Flee attempt unsuccessfull!");
            fight(player1);
        }
        else{
            System.out.println("You successfully escaped!");
            player1.ScoreIncreasing();
        }
    }    
    //case for fighting
    public static void fight(Player player1){
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        System.out.println("Prepare for battle!");
        System.out.println("Press any letter then ENTER to continue...");
        String any = sc.next();
        System.out.println("********************");        
        int win = r.nextInt(10);//0123456789
        player1.useSpecialMove();
        //decides that the player wins the battle 60% of the time.
        if(win <= 6){
            System.out.println("Player wins! Increase score by 2 points!");
            //score + 2 points
            player1.WinScore();
        }
        //lose
        else{
            System.out.println("Player loses! Lose 1 health point!");
            //health - 1 point
            player1.HealthDecreasing();
        }
        player1.Status();
        //back to the case for moving
        Move(player1);
    }

}
