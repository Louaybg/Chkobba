package org.example.chkobba;

import org.example.chkobba.Entity.Card;
import org.example.chkobba.Entity.Gameservice;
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
		gameservice.createDeck();
		gameservice.GetPlayers();

















	}





}
