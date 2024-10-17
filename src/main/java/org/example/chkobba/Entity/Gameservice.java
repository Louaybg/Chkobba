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
    public static void addToTable( ArrayList<Card> chosenCards, ArrayList<Card> table){
        table.add(chosenCards);
        chosenCards.clear();
    }

    public static void choosingCards(Player player1 , ArrayList<Card> Table ){
        ArrayList<Card> chosenCardsFromTable= new ArrayList<>();
        Scanner yourCard = new Scanner(System.in);
        System.out.println("table cards are :"+ Table);
        System.out.println("your cards are : " + player1.cards);
        System.out.print("choose your index card : ");
        int numOfCard = yourCard.nextInt();
        while ((numOfCard > player1.cards.size() )||( numOfCard <= 0 )) {
            System.out.print("choose your index card : ");
            numOfCard = yourCard.nextInt();
        }
        chosenCardsFromTable.add(player1.cards.get(numOfCard-1));
        player1.cards.remove(numOfCard-1);

        Scanner numOfWantedCardsFromTable = new Scanner(System.in);
        System.out.println("table cards are :"+Table);
        System.out.print("how many cards from the table are you choosing : ");
        int cardsfromtable=numOfWantedCardsFromTable.nextInt();
        while ((cardsfromtable > Table.size() )||( cardsfromtable < 0 )) {
            System.out.print("wrong , how many cards from the table are you choosing :  ");
            cardsfromtable = numOfWantedCardsFromTable.nextInt();
        }
        if (cardsfromtable ==0){
            addToTable(chosenCardsFromTable, Table);
            System.out.println("new card have been added to the table no won cards for you ");
            return;
        }
        if (cardsfromtable != 0){
            int indexFromTable ;
            Scanner indexOfTableCards = new Scanner(System.in);
            for (int i = 0; i < cardsfromtable+1; i++) {
                System.out.println("table cards are :"+ Table);
                System.out.println("choose index of the cards on the table  :");
                indexFromTable=indexOfTableCards.nextInt();
                while (indexFromTable>Table.size()||indexFromTable<0) {
                    System.out.println("choose index of the cards on the table again  :");
                    indexFromTable=indexOfTableCards.nextInt();
                }
                chosenCardsFromTable.add(Table.get(indexFromTable-1));
                Table.remove(indexFromTable-1);
            }
        }
        if (checkSum(chosenCardsFromTable)){
            cardsWonUpdate()#
            System.out.println("congrats your won cards have been updated !");
            return;
        }
        addToTable(chosenCardsFromTable, Table);
        System.out.println("your sum was not correct you have now lost your card ");
    }
    public static boolean checkSum(ArrayList<Card> chosenCards ){
        int target = chosenCards.getFirst().number  ;
        int sum = 0 ;
        for (int i = 1; i < chosenCards.size(); i++) {
            sum += chosenCards.get(i).number;
        }
        if (sum == target) {
            return true;
        }
        return false;
    }






}
