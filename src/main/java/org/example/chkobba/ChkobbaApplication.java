package org.example.chkobba;
import org.example.chkobba.Entity.Card;
import org.example.chkobba.Entity.Gameservice;
import org.example.chkobba.Entity.Player;
import org.example.chkobba.Entity.Playerservice;
import org.springframework.boot.SpringApplication;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.logging.Logger;


public class ChkobbaApplication {
    static Playerservice playerservice = new Playerservice();
    static Gameservice gameservice = new Gameservice();

    static Logger LOGGER = Logger.getLogger(ChkobbaApplication.class.getName());

    public static void main(String[] args) {
        SpringApplication.run(ChkobbaApplication.class, args);
        int players = gameservice.GetPlayers();
        if (players == 2) {
            Player player1 ;
            Player player2 ;
            Scanner name1 = new Scanner(System.in);
            System.out.print("player 1 Please enter your name: ");
            player1 = new Player(name1.nextLine(), 0);
            Scanner name2 = new Scanner(System.in);
            System.out.print("player 2 Please enter your name: ");
            player2 = new Player(name2.nextLine(), 0);


            while ((player1.getScore() < 11) && (player2.getScore() < 11)) {
                System.out.println(player1.getName()+"has a score of "+ player1.getScore()+" and "+player2.getName()+" has a score of "+ player2.getScore());
                System.out.println("GAME STARTS !");
                player1.getCards().clear();
                player1.getWonCards().clear();
                player2.getCards().clear();
                player2.getWonCards().clear();
                ArrayList<Card> deck = gameservice.createDeck();
                ArrayList<Card> table = new ArrayList<>();
                playerservice.refill(player1, deck);
                playerservice.refill(player2, deck);
                gameservice.fillTable(deck, table);
                int counter = 1 ;
                while (!deck.isEmpty() || !player1.getCards().isEmpty() || !player2.getCards().isEmpty()) {
                    boolean player1Turn = true;

                    while (!player1.getCards().isEmpty() || !player2.getCards().isEmpty()) {
                        if (counter == 6){
                            System.out.println("LAST ROUND EVERY CARD COUNTS !");
                            counter = 1 ;
                        }
                        if (player1Turn) {
                            System.out.println(player1.getName() + "'s turn");
                            gameservice.Round2P(player1, player2, table);
                        } else {
                            System.out.println(player2.getName() + "'s turn");
                            gameservice.Round2P(player2, player1, table);
                        }

                        player1Turn = !player1Turn;
                    }
                    if (deck.isEmpty()) {
                        break;
                    }
                    System.out.println("refilling cards ");
                    playerservice.refill(player1, deck);
                    playerservice.refill(player2, deck);
                    counter++;
                    System.out.println("Cards refilled");

                }
                gameservice.LastRound(player1, player2, table);
                playerservice.end2pGame(player1, player2);
                System.out.println("ROUND1 OF THE GAME ENDS");
                System.out.println("player1: " + player1.getName() + " score : " + player1.getScore());
                System.out.println("player2: " + player2.getName() + " score : " + player2.getScore());

            }
            System.out.print("Game ended and ");
            if (player1.getScore() >= 11) {
                System.out.println("Player "+player1.getName() + " wins!");
            }else{
                System.out.println("Player "+player2.getName() + " wins!");
            }


        }
        if (players == 4) {
            Player player1 ;
            Player player2 ;
            Player player3 ;
            Player player4 ;
            Scanner name1 = new Scanner(System.in);
            System.out.println("player 1 Please enter your name: ");
            player1 = new Player(name1.nextLine(), 0);
            Scanner name2 = new Scanner(System.in);
            System.out.println("player 2 Please enter your name: ");
            player2 = new Player(name2.nextLine(), 0);
            Scanner name3 = new Scanner(System.in);
            System.out.println("player 3 Please enter your name: ");
            player3 = new Player(name3.nextLine(), 0);
            Scanner name4 = new Scanner(System.in);
            System.out.println("player 4 Please enter your name: ");
            player4 = new Player(name4.nextLine(), 0);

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
