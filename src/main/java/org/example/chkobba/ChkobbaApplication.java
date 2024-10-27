package org.example.chkobba;

import org.example.chkobba.Entity.Card;
import org.example.chkobba.Entity.Gameservice;
import org.example.chkobba.Entity.Player;
import org.example.chkobba.Entity.Playerservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import static org.example.chkobba.Entity.CardType.*;
import java.util.ArrayList;
import java.util.Collections;

@SpringBootApplication
public class ChkobbaApplication {
	Playerservice playerservice = new Playerservice();
	Gameservice gameservice = new Gameservice();
	public void main(String[] args) {
		SpringApplication.run(ChkobbaApplication.class, args);
		int players = gameservice.GetPlayers();
		if (players==2){
			Player player1 = new Player("ahmed",0);
			Player player2 = new Player("kou",0);
			while ((player1.getScore() < 11 )&&(player2.getScore()<11)){
				System.out.println("game starts");
				ArrayList<Card> deck = gameservice.createDeck();
				ArrayList<Card> table = new ArrayList<>();
				playerservice.refill(player1, deck);
				playerservice.refill(player2, deck);
				gameservice.fillTable(deck, table);
				while (!deck.isEmpty() || !player1.getCards().isEmpty() || !player2.getCards().isEmpty() ) {
					while (!player1.getCards().isEmpty() && !player2.getCards().isEmpty()) {
						if (player1.getCards().size() == player2.getCards().size()) {
							gameservice.Round(player1, player2, table);
						}
						if (player1.getCards().size() < player2.getCards().size()) {
							gameservice.Round(player2, player1, table);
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
			}
		}
		if (players==4){

		}


	}





}
