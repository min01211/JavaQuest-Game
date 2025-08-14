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
public class Knight extends Player {
    //set instacne varaible to name and skill
    private String name;
    private String skill;
    //set the constructor
    public Knight (int healthpoint, int score){
        super(healthpoint, score);
        this.name = "Knight";
        this.skill = "'Slash with Sword'";        
    }    
    //method for returnning skill
    public String getSpecialMove(){
        return skill;
    }
    //print skill name    
    public void useSpecialMove(){
        System.out.println("The Knight slashes with a sword!");
    }
    //print status
    public void Status(){
        System.out.println("");
        System.out.println(this.name + "Status: ");
        System.out.println("Health: " + super.Health());
        System.out.println("Score: " + super.Score());
        System.out.println("The " + this.name + "'s special move is " + this.skill);
    }
}