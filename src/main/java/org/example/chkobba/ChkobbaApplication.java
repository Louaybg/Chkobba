package org.example.chkobba;

import org.example.chkobba.Entity.Card;
import org.example.chkobba.Entity.Gameservice;
import org.example.chkobba.Entity.Player;
import org.example.chkobba.Entity.Playerservice;
import org.springframework.boot.SpringApplication;
import java.util.ArrayList;
import java.util.logging.Logger;


public class ChkobbaApplication {
    static Playerservice playerservice = new Playerservice();
    static Gameservice gameservice = new Gameservice();

    static Logger LOGGER = Logger.getLogger(ChkobbaApplication.class.getName());

    public static void main(String[] args) {
        SpringApplication.run(ChkobbaApplication.class, args);
        int players = gameservice.GetPlayers();
        if (players == 2) {
            Player player1 = new Player("ahmed", 0);
            Player player2 = new Player("kou", 0);
            while ((player1.getScore() < 11) && (player2.getScore() < 11)) {
                ArrayList<Card> empty = new ArrayList<>();
                System.out.println("game starts");
                player1.setCards(empty);
                player2.setWonCards(empty);
                ArrayList<Card> deck = gameservice.createDeck();
                ArrayList<Card> table = new ArrayList<>();
                playerservice.refill(player1, deck);
                playerservice.refill(player2, deck);
                gameservice.fillTable(deck, table);
                while (!deck.isEmpty() || !player1.getCards().isEmpty() || !player2.getCards().isEmpty()) {
                    while (!player1.getCards().isEmpty() && !player2.getCards().isEmpty()) {
                        if (player1.getCards().size() == player2.getCards().size()) {
                            System.out.println("player1 turn");
                            gameservice.Round2P(player1, player2, table);
                        }
                        if (player1.getCards().size() < player2.getCards().size()) {
                            System.out.println("player2 turn");
                            gameservice.Round2P(player2, player1, table);
                        }
                    }
                    if (deck.isEmpty() && player1.getCards().isEmpty() && player2.getCards().isEmpty()) {
                        break;
                    }
                    System.out.println("refilling cards ");
                    playerservice.refill(player1, deck);
                    playerservice.refill(player2, deck);
                    System.out.println("Cards refilled");
                }
                gameservice.LastRound(player1, player2, table);
                playerservice.end2pGame(player1, player2);
                System.out.println("Game ended");
                System.out.println("player1: " + player1.getName() + " score : " + player1.getScore());
                System.out.println("player2: " + player2.getName() + " score : " + player2.getScore());
                if (player1.getScore() >= 11) {
                    System.out.println("Player 1 wins!");
                }
                if (player2.getScore() >= 11) {
                    System.out.println("Player 2 wins!");
                }
            }
        }
        if (players == 4) {
            Player player1 = new Player("ahmed", 0);
            Player player2 = new Player("kou", 0);
            Player player3 = new Player("barhou", 0);
            Player player4 = new Player("lou", 0);
            while ((player1.getScore() < 11) && (player2.getScore() < 11)) {
                System.out.println("game starts");
                player1.setWonCards(null);
                player2.setWonCards(null);
                player3.setWonCards(null);
                player4.setWonCards(null);
                ArrayList<Card> deck = gameservice.createDeck();
                ArrayList<Card> table = new ArrayList<>();
                playerservice.refill(player1, deck);
                playerservice.refill(player2, deck);
                playerservice.refill(player3, deck);
                playerservice.refill(player4, deck);
                gameservice.fillTable(deck, table);
                while (!deck.isEmpty() || !player1.getCards().isEmpty() || !player2.getCards().isEmpty() || !player3.getCards().isEmpty() || !player4.getCards().isEmpty()) {
                    while (!player1.getCards().isEmpty() && !player2.getCards().isEmpty() && !player3.getCards().isEmpty() && !player4.getCards().isEmpty()) {
                        if ((player1.getCards().size() == player2.getCards().size()) && (player1.getCards().size() == player3.getCards().size()) && (player1.getCards().size() == player4.getCards().size())) {
                            gameservice.Round4P(player1, player2, player3, player4, table);
                        }
                        if (player1.getCards().size() < player2.getCards().size()) {
                            gameservice.Round4P(player2, player1, player3, player4, table);
                        }
                        if ((player1.getCards().size() == player2.getCards().size()) && (player1.getCards().size() < player3.getCards().size())) {
                            gameservice.Round4P(player3, player1, player2, player4, table);
                        }
                        if ((player1.getCards().size() == player2.getCards().size()) && (player1.getCards().size() == player3.getCards().size()) && (player1.getCards().size() < player4.getCards().size())) {
                            gameservice.Round4P(player4, player1, player2, player3, table);
                        }
                        if (deck.isEmpty() && player1.getCards().isEmpty() && player2.getCards().isEmpty() && player3.getCards().isEmpty() && player4.getCards().isEmpty()) {
                            break;
                        }
                        playerservice.refill(player1, deck);
                        playerservice.refill(player2, deck);
                        playerservice.refill(player3, deck);
                        playerservice.refill(player4, deck);
                    }

                }
                gameservice.lastRound4p(player1, player2, player3, player4, table);
                playerservice.end4pGame(player1, player2, player3, player4);
                System.out.println("Game ended");
                System.out.println("player1and3: " + player1.getName() + "+" + player3.getName() + "score" + player1.getScore());
                System.out.println("player2and4: " + player2.getName() + "+" + player4.getName() + "score" + player2.getScore());
                if (player1.getScore() >= 11) {
                    System.out.println("Player1 & 3 wins!");
                }
                if (player2.getScore() >= 11) {
                    System.out.println("Player2 & 4 wins!");
                }
            }


        }

    }

}
