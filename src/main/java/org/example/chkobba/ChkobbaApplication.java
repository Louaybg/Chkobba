package org.example.chkobba;

import org.example.chkobba.Entity.Card;
import org.example.chkobba.Entity.Gameservice;
import org.example.chkobba.Entity.Player;
import org.example.chkobba.Entity.Playerservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.task.TaskExecutionProperties;

import static org.example.chkobba.Entity.CardType.*;
import java.util.ArrayList;
import java.util.Collections;

@SpringBootApplication
public class ChkobbaApplication {
	private final TaskExecutionProperties taskExecutionProperties;
	Playerservice playerservice = new Playerservice();
	Gameservice gameservice = new Gameservice();

	public ChkobbaApplication(TaskExecutionProperties taskExecutionProperties) {
		this.taskExecutionProperties = taskExecutionProperties;
	}

	public void main(String[] args) {
		SpringApplication.run(ChkobbaApplication.class, args);
		int players = gameservice.GetPlayers();
		if (players==2){
			Player player1 = new Player("ahmed",0);
			Player player2 = new Player("kou",0);
			while ((player1.getScore() < 11 )&&(player2.getScore()<11)){
				System.out.println("game starts");
				player1.getWonCards().clear();
				player2.getWonCards().clear();
				ArrayList<Card> deck = gameservice.createDeck();
				ArrayList<Card> table = new ArrayList<>();
				playerservice.refill(player1, deck);
				playerservice.refill(player2, deck);
				gameservice.fillTable(deck, table);
				while (!deck.isEmpty() || !player1.getCards().isEmpty() || !player2.getCards().isEmpty() ) {
					while (!player1.getCards().isEmpty() && !player2.getCards().isEmpty()) {
						if (player1.getCards().size() == player2.getCards().size()) {
							gameservice.Round2P(player1, player2, table );
						}
						if (player1.getCards().size() < player2.getCards().size()) {
							gameservice.Round2P(player2, player1, table );
						}
					}
					if (deck.isEmpty()&& player1.getCards().isEmpty() && player2.getCards().isEmpty()) {
						break;
					}
					playerservice.refill(player1, deck);
					playerservice.refill(player2, deck);
				}
				gameservice.LastRound(player1, player2, table);
				playerservice.end2pGame(player1, player2);
				System.out.println("Game ended");
				System.out.println("player1: " + player1.getName()+"score"+player1.getScore());
				System.out.println("player2: " + player2.getName()+"score"+player2.getScore());
				if (player1.getScore()>=11){
					System.out.println("Player 1 wins!");
				}
				if (player2.getScore()>=11){
					System.out.println("Player 2 wins!");
				}
		    }
		}
		if (players==4){
			Player player1 = new Player("ahmed",0);
			Player player2 = new Player("kou",0);
			Player player3 = new Player("barhou",0);
			Player player4 = new Player("lou",0);
			while ((player1.getScore() < 11 )&&(player2.getScore()<11)){
				System.out.println("game starts");
				player1.getWonCards().clear();
				player2.getWonCards().clear();
				player3.getWonCards().clear();
				player4.getWonCards().clear();
				ArrayList<Card> deck = gameservice.createDeck();
				ArrayList<Card> table = new ArrayList<>();
				playerservice.refill(player1, deck);
				playerservice.refill(player2, deck);
				playerservice.refill(player3, deck);
				playerservice.refill(player4, deck);
				gameservice.fillTable(deck, table);
				while (!deck.isEmpty() || !player1.getCards().isEmpty() || !player2.getCards().isEmpty() || !player3.getCards().isEmpty() || !player4.getCards().isEmpty()) {
					while (!player1.getCards().isEmpty() && !player2.getCards().isEmpty() && !player3.getCards().isEmpty() && !player4.getCards().isEmpty()) {
						if ((player1.getCards().size() == player2.getCards().size())&&(player1.getCards().size() == player3.getCards().size())&&(player1.getCards().size() == player4.getCards().size())) {
							gameservice.Round4P(player1, player2,player3,player4 ,table);
						}
						if (player1.getCards().size() < player2.getCards().size()) {
							gameservice.Round4P(player2, player1, player3,player4,table);
						}
						if((player1.getCards().size() == player2.getCards().size())&&(player1.getCards().size() < player3.getCards().size())){
							gameservice.Round4P(player3, player1, player2,player4,table);
						}
						if((player1.getCards().size() == player2.getCards().size())&&(player1.getCards().size() == player3.getCards().size())&&(player1.getCards().size() < player4.getCards().size())){
							gameservice.Round4P(player4, player1, player2,player3,table);
						}
						if (deck.isEmpty()&& player1.getCards().isEmpty() && player2.getCards().isEmpty()&& player3.getCards().isEmpty() && player4.getCards().isEmpty()) {
							break;
						}
						playerservice.refill(player1, deck);
						playerservice.refill(player2, deck);
						playerservice.refill(player3, deck);
						playerservice.refill(player4, deck);
					}

				}
				gameservice.lastRound4p(player1, player2, player3 ,player4,table);
				playerservice.end4pGame(player1, player2, player3 ,player4);
				System.out.println("Game ended");
				System.out.println("player1and3: " + player1.getName()+"+"+player3.getName()+"score"+player1.getScore());
				System.out.println("player2and4: " + player2.getName()+"+"+player4.getName()+"score"+player2.getScore());
				if (player1.getScore()>=11){
					System.out.println("Player1 & 3 wins!");
				}
				if (player2.getScore()>=11){
					System.out.println("Player2 & 4 wins!");
				}
			}


		}

	}

}
