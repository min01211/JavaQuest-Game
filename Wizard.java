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
public class Wizard extends Player{
    //set instacne varaible to name and skill
    private String name;
    private String skill;
    //set the constructor
    public Wizard (int healthpoint, int score){
        super(healthpoint, score);
        this.name = "Wizard";
        this.skill = "'Cast a Spell'";        
    }
    //method for returnning skill    
    public String getSpecialMove(){
        return skill;
    }
    //print skill name 
    public void useSpecialMove(){
        System.out.println("The Wizard casts a spell!");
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