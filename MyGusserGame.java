package GusserGame;

import java.util.Scanner;

class Guesser{
    int GuesserNumber;
    public  int guesserNum(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Guesser Kindly give a number:");
        GuesserNumber = sc.nextInt();
        return GuesserNumber;
    }
}
class Player{
    int PlayerNumber;
    public  int PlayerNum(){
        Scanner sc = new Scanner(System.in);
        PlayerNumber = sc.nextInt();
        return PlayerNumber;
    }
}
class Umpire{
    int guesserNum;
    int player1;
    int player2;
    int player3;
    public void CollectNumberFromGuesser(){
        Guesser gu = new Guesser();
        guesserNum = gu.guesserNum();
    }
    public void CollectNumberFromPlayer(){
        Player p1 = new Player();
        Player p2 = new Player();
        Player p3 = new Player();
        System.out.print("Player1 Kindly give a number:");
        player1 = p1.PlayerNum();
        System.out.print("Player2 Kindly give a number:");
        player2 = p2.PlayerNum();
        System.out.print("Player3 Kindly give a number:");
        player3 = p3.PlayerNum();
    }
    public void compare(){
        if(guesserNum==player1){
            if(guesserNum==player2 && guesserNum==player3){
                System.out.println("All Player won the game");
            }else if(guesserNum==player2){
                System.out.println("Player1 and player2 won the game.");
            }else System.out.println("Player1 won the game.");
        }else if(guesserNum==player2){
            if(guesserNum==player3){
                System.out.println("Player2 and player3 won the game.");
            }else System.out.println("Player2 won the game.");
        }else if(guesserNum==player3) System.out.println("Player3 won the game.");
        else System.out.println("All player lost the game.");
    }


}
public class MyGusserGame {
    static void main() {
        System.out.println("-------Game Start--------");
        Umpire um = new Umpire();
        um.CollectNumberFromGuesser();
        um.CollectNumberFromPlayer();
        um.compare();
        System.out.println("-------Game over--------");

    }
}
