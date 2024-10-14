package org.example.chkobba.Entity;
import static org.example.chkobba.Entity.CardType.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Gameservice {
//    public static int GetPlayers(){
//        Scanner numPlayers = new Scanner(System.in);
//        System.out.print("Get Players : ");
//        return numPlayers.nextInt();
//    }
//    ArrayList<Card> deck = new ArrayList<Card>() ;
//    ArrayList<Card> Table  = new ArrayList<Card>() ;
    public static void fillTable(ArrayList<Card> deck , ArrayList<Card> Table){
        for (int i = 0; i < 4; i++) {
            Table.add(deck.removeFirst());
        }
    }
    public static void addToTable( ArrayList<Card> hand, ArrayList<Card> table , int index){
        table.add(hand.remove(index));
    }

    public static void choosingCards(Player player1 , ArrayList<Card> Table ,ArrayList<Card> chosenCards ){
        Scanner yourCard = new Scanner(System.in);
        System.out.println(player1.cards);
        System.out.print("choose your index card : ");
        int numOfCard = yourCard.nextInt();
        while ((numOfCard > player1.cards.size() )||( numOfCard <= 0 )) {
            System.out.print("choose your index card : ");
            numOfCard = yourCard.nextInt();
        }
        int actualnumOfCard =numOfCard-1;
        Scanner numOfWantedCardsFromTable = new Scanner(System.in);
        System.out.println(Table);
        System.out.print("how many cards from the table are you choosing : ");
        int cardsfromtable=numOfWantedCardsFromTable.nextInt();
        while ((cardsfromtable > player1.cards.size() )||( cardsfromtable < 0 )) {
            System.out.print("how many cards from the table are you choosing :  ");
            cardsfromtable = yourCard.nextInt();
        }
        if (cardsfromtable != 0){
          for (int i = 0; i < cardsfromtable; i++) {
              System.out.println("choose index of the cards on the table  :");
              Scanner indexOfTableCards = new Scanner(System.in);









          }
        }
        if (cardsfromtable ==0){
            addToTable(player1.cards,Table,actualnumOfCard);
        }


    }
    public static boolean checkSum(ArrayList<Card> chosenCards , Card yourCard  ){
        int target = yourCard.number ;
        int sum = 0 ;
        for (int i = 0; i < chosenCards.size(); i++) {
            sum += chosenCards.get(i).number;
        }
        if (sum == target) {
            return true;
        }
        return false;
    }






}
