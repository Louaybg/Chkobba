package org.example.chkobba.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import static java.nio.file.Files.size;
import static org.example.chkobba.Entity.CardType.*;


@Component
public class Playerservice {
    public void refill(Player player, ArrayList<Card> deck) {
        for (int i = 0; i < 3; i++) {
            player.cards.add(deck.removeFirst());
        }
    }
    public void scoreUp(Player player){
        player.score=player.score+1;
    }
    public void cardsWonUpdate(Player player, ArrayList<Card> chosenCards ){
        player.wonCards.addAll(chosenCards);
        chosenCards.clear();
    }
    public void numOfCards4P (Player player1,Player player2,Player player3,Player player4){
        if ((player1.wonCards.size() + player3.wonCards.size()) == 20){
            System.out.println("each team has 20 cards ,no one gets a point ");
            return;
        }
        if ((player1.wonCards.size() + player3.wonCards.size()) > 20){
            scoreUp(player1);
            scoreUp(player3);
            return;
        }
        scoreUp(player4);
        scoreUp(player2);

    }
    public void numOfCards2P (Player player1,Player player2){
        if (player1.wonCards.size() == 20 ) {
            System.out.println("each player has 20 cards ,no one gets a point ");
            return;
        }
        if (player1.wonCards.size() > 20 ) {
            scoreUp(player1);return;
        }
        scoreUp(player2);
    }
    public void sevenDiamonds(Player player){
        Card importantCard = new Card(7,DIAMOND);
        if (player.wonCards.contains(importantCard)){
            scoreUp(player);
        }
    }
    public void diamondsCounter (Player player1,Player player2){
        int counterP1 = 0 ;
        for (int i = 0; i < player1.wonCards.size() ; i++) {
            if (player1.wonCards.get(i).type.equals(DIAMOND)){
                counterP1++;
            }
        }
        if (counterP1 == 5){
            System.out.println("no one gets a point");
            return;
        }
        if (counterP1 > 5){
            scoreUp(player1);
            return;
        }
        scoreUp(player2);

    }
    public void numOf7and6 (Player player1,Player player2) {
        if(countNumber(player1.wonCards , 7)== 2){
            if (countNumber(player2.wonCards , 6)== 2){
                System.out.println("no one gets a point");
                return;
            }
            if (countNumber(player1.wonCards , 6)> 2){
                scoreUp(player1);return;
            }
            scoreUp(player2);
            return;
        }
        if (countNumber(player1.wonCards , 7)> 2){
            scoreUp(player1);return;
        }
        scoreUp(player2);
    }
    public int countNumber(ArrayList<Card> wonCard, int number){
        int count = 0;
        for(Card card:wonCard){
            if (card.number==number){
                count++;
            }
        }
        return count;
    }


    public void end2pGame(Player player1 , Player player2) {
        numOfCards2P(player1, player2);
        sevenDiamonds(player1);
        sevenDiamonds(player2);
        diamondsCounter(player1, player2);
        numOf7and6(player1, player2);
    }
    public void end4pGame(Player player1 , Player player2 , Player player3 ,Player player4) {
        Player player1und3 = new Player(player1.name+"+"+player3.name , player1.score +player3.score);
        Player player2und4 = new Player(player2.name+"+"+player4.name , player2.score +player4.score);
        player1und3.wonCards.addAll(player1.wonCards);
        player1und3.wonCards.addAll(player3.wonCards);
        player2und4.wonCards.addAll(player2.wonCards);
        player2und4.wonCards.addAll(player4.wonCards);
        numOfCards2P(player1und3, player2und4);
        sevenDiamonds(player1und3);
        sevenDiamonds(player2und4);
        diamondsCounter(player1und3, player2und4);
        numOf7and6(player1und3, player2und4);
        player1.score =player1.score+ player1und3.score;
        player2.score =player2.score+ player2und4.score;
        player3.score =player3.score+ player1und3.score;
        player4.score =player4.score+ player2und4.score;
    }

}
