package org.example.chkobba.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import static org.example.chkobba.Entity.CardType.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.Collections;
@Service
public class Gameservice {
    public int GetPlayers(){
        int players = 0 ;
        while ((players != 2 ) && (players != 4) ){
            System.out.print("2 or 4 players : ");
            Scanner numPlayers1= new Scanner(System.in);
            players = numPlayers1.nextInt();
            if (players != 4 && players != 2){
                System.out.println("Invalid input what is the correct number of player ! ");
            }else {
                System.out.println("number of players is : " + players);
            }
        }
        return players;
    }
    Playerservice playerservice= new Playerservice() ;
    public  void fillTable(ArrayList<Card> deck , ArrayList<Card> Table){
        for (int i = 0; i < 4; i++) {
            Table.add(deck.removeFirst());
        }
    }
    public  void addToTable( ArrayList<Card> chosenCards, ArrayList<Card> table){
        table.addAll(chosenCards);
    }
    public void Round2P(Player player1,Player player2 , ArrayList<Card> Table ){
        ArrayList<Card> chosenCardsFromTable= new ArrayList<>();
        Scanner yourCard = new Scanner(System.in);
        System.out.println("table cards are :"+ Table);
        System.out.println("your cards are : " + player1.cards);
        System.out.print("choose your index card : ");
        int numOfCard = yourCard.nextInt();
        while ((numOfCard > player1.cards.size() )||( numOfCard <= 0 )) {
            System.out.print("choose your index card : ");
            Scanner yourCard1 = new Scanner(System.in);
            numOfCard = yourCard1.nextInt();
        }
        chosenCardsFromTable.add(player1.cards.get(numOfCard-1));
        player1.cards.remove(numOfCard-1);

        Scanner numOfWantedCardsFromTable = new Scanner(System.in);
        System.out.println("table cards are :"+Table);
        System.out.print("how many cards from the table are you choosing : ");
        int cardsfromtable=numOfWantedCardsFromTable.nextInt();
        while ((cardsfromtable > Table.size() )||( cardsfromtable < 0 )) {
            Scanner numOfWantedCardsFromTable1 = new Scanner(System.in);
            System.out.print("wrong , how many cards from the table are you choosing :  ");
            cardsfromtable = numOfWantedCardsFromTable1.nextInt();
        }
        if (cardsfromtable ==0){
            addToTable(chosenCardsFromTable, Table);
            System.out.println("new card have been added to the table , no won cards for you "+player1.getName());
            return;
        }
        if (cardsfromtable != 0){
            int indexFromTable ;
            Scanner indexOfTableCards = new Scanner(System.in);
            for (int i = 0; i < cardsfromtable; i++) {
                System.out.println("table cards are :"+ Table);
                System.out.print("choose index of the cards on the table  :");
                indexFromTable=indexOfTableCards.nextInt();
                while (indexFromTable>Table.size()||indexFromTable<0) {
                    Scanner indexOfTableCards1 = new Scanner(System.in);
                    System.out.print("choose index of the cards on the table again  :");
                    indexFromTable=indexOfTableCards1.nextInt();
                }
                chosenCardsFromTable.add(Table.get(indexFromTable-1));
                Table.remove(indexFromTable-1);
            }
        }
        if (checkSum(chosenCardsFromTable)){
            playerservice.cardsWonUpdate(player1 , chosenCardsFromTable);
            System.out.println("congrats "+player1.getName()+" your won cards have been updated !");
            if (Table.isEmpty()){
                System.out.println("chkobba");
                player1.score= player1.score+1;
            }
            updateLastEat2P(player1 , player2);
            return ;
        }
        addToTable(chosenCardsFromTable, Table);
        System.out.println("your sum was not correct you have now lost your card "+player1.getName());
    }
    public void Round4P(Player player1,Player player2 , Player player3,Player player4,ArrayList<Card> Table ){
        ArrayList<Card> chosenCardsFromTable= new ArrayList<>();
        Scanner yourCard = new Scanner(System.in);
        System.out.println("table cards are :"+ Table);
        System.out.println("your cards are : " + player1.cards);
        System.out.print("choose your index card : ");
        int numOfCard = yourCard.nextInt();
        while ((numOfCard > player1.cards.size() )||( numOfCard <= 0 )) {
            System.out.print("choose your index card : ");
            Scanner yourCard1 = new Scanner(System.in);
            numOfCard = yourCard1.nextInt();
        }
        chosenCardsFromTable.add(player1.cards.get(numOfCard-1));
        player1.cards.remove(numOfCard-1);

        Scanner numOfWantedCardsFromTable = new Scanner(System.in);
        System.out.println("table cards are :"+Table);
        System.out.print("how many cards from the table are you choosing : ");
        int cardsfromtable=numOfWantedCardsFromTable.nextInt();
        while ((cardsfromtable > Table.size() )||( cardsfromtable < 0 )) {
            Scanner numOfWantedCardsFromTable1 = new Scanner(System.in);
            System.out.print("wrong , how many cards from the table are you choosing :  ");
            cardsfromtable = numOfWantedCardsFromTable1.nextInt();
        }
        if (cardsfromtable ==0){
            addToTable(chosenCardsFromTable, Table);
            System.out.println("new card have been added to the table , no won cards for you ");
            return;
        }
        if (cardsfromtable != 0){
            int indexFromTable ;
            Scanner indexOfTableCards = new Scanner(System.in);
            for (int i = 0; i < cardsfromtable; i++) {
                System.out.println("table cards are :"+ Table);
                System.out.println("choose index of the cards on the table  :");
                indexFromTable=indexOfTableCards.nextInt();
                while (indexFromTable>Table.size()||indexFromTable<0) {
                    Scanner indexOfTableCards1 = new Scanner(System.in);
                    System.out.println("choose index of the cards on the table again  :");
                    indexFromTable=indexOfTableCards1.nextInt();
                }
                chosenCardsFromTable.add(Table.get(indexFromTable-1));
                Table.remove(indexFromTable-1);
            }
        }
        if (checkSum(chosenCardsFromTable)){
            playerservice.cardsWonUpdate(player1 , chosenCardsFromTable);
            System.out.println("congrats your won cards have been updated !");
            if (Table.isEmpty()){
                System.out.println("CHKOBBA !");
                player1.score= player1.score+1;
            }
            updateLaseEat4P(player1 , player2, player3 , player4);
            return ;
        }
        addToTable(chosenCardsFromTable, Table);
        System.out.println("your sum was not correct you have now lost your card ");
    }

    public void updateLastEat2P(Player player1 , Player player2){
        player1.lasteat=true ;
        player2.lasteat = false ;
    }
    public void updateLaseEat4P(Player player1 , Player player2, Player player3 , Player player4 ){
        player1.lasteat=true  ;
        player2.lasteat=false ;
        player3.lasteat=false ;
        player4.lasteat=false ;

    }
    /**
     * check sum of a list
     * @return a true statement if the sum is correct
     */
    public boolean checkSum(ArrayList<Card> chosenCards ){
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
    public void LastRound(Player player1 , Player player2 , ArrayList<Card> Table ){
        if (player1.lasteat){
            playerservice.cardsWonUpdate(player1 , Table);
            System.out.println(player1.getName()+" got the rest of the cards");
            return;
        }
        playerservice.cardsWonUpdate(player2 , Table);
        System.out.println(player2.getName()+" got the rest of the cards");
    }
    public void lastRound4p(Player player1 , Player player2,Player player3 , Player player4 , ArrayList<Card> Table ){
        if (player1.lasteat){
            playerservice.cardsWonUpdate(player1 , Table);
        }
        if (player2.lasteat){
            playerservice.cardsWonUpdate(player2 , Table);
        }
        if (player3.lasteat){
            playerservice.cardsWonUpdate(player3 , Table);
        }
        if (player4.lasteat){
            playerservice.cardsWonUpdate(player4 , Table);
        }
    }
    public ArrayList<Card> createDeck(){
        ArrayList<Card> deck = new ArrayList<>();
        for (int i = 1; i < 11; i++) {
            for (CardType cardType : CardType.values()) {
                deck.add(new Card(i,cardType)) ;
            }
        }
        Collections.shuffle(deck);
        return deck ;
    }






}
