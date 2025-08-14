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
public class Thief extends Player {
    //set instacne varaible to name and skill
    private String name;
    private String skill;
    //set constructor
    public Thief (int healthpoint, int score){
        super(healthpoint, score);
        this.name = "Thief";
        this.skill = "'Sneak By'";        
    }    
    //method for returnning skill
    public String getSpecialMove(){
        return skill;
    }
    //print skill name 
    public void useSpecialMove(){
        System.out.println("The Thief sneaks by!");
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