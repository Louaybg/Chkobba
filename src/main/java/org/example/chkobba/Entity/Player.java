package org.example.chkobba.Entity;

import java.util.ArrayList;

public class Player {
    String name;
    int score;
    ArrayList<Card> cards ;
    ArrayList<Card> wonCards ;
    public Player(String name, int score) {
        this.name = name;
        this.score = score;
        cards = new ArrayList<>();
        wonCards = new ArrayList<>();
    }
}
