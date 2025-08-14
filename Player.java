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
public abstract class Player {
    //set instance varaible to healthpoint, and score
    private int healthpoint;
    private int score;
    //set the constructor of super class
    public Player(int healthpoint, int score){
        this.healthpoint = healthpoint;
        this.score = score;
    }
    //set abstract methods
    public abstract String getSpecialMove();
    public abstract void useSpecialMove();
    public abstract void Status();
    //methods
    public void ScoreIncreasing(){
        this.score += 1;
    }
    public void WinScore(){
         this.score += 2;
    }
    public void HealthDecreasing(){
        this.healthpoint -= 1;
    }
    public int Health(){
        return this.healthpoint;
    }
    public int Score(){
        return this.score;
    }
     

}
