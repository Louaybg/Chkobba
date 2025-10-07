package org.example.chkobba.Entity;

import java.util.ArrayList;

public class Player {
    String name;
    int score;
    boolean lasteat;
    ArrayList<Card> cards ;
    ArrayList<Card> wonCards ;
    public Player(String name, int score) {
        this.name = name;
        this.score = score;
        this.lasteat = false;
        cards = new ArrayList<>();
        wonCards = new ArrayList<>();
    }

    public Player() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public boolean isLasteat() {
        return lasteat;
    }

    public void setLasteat(boolean lasteat) {
        this.lasteat = lasteat;
    }

    public ArrayList<Card> getCards() {
        return cards;
    }

    public void setCards(ArrayList<Card> cards) {
        this.cards = cards;
    }

    public ArrayList<Card> getWonCards() {
        return wonCards;
    }

    public void setWonCards(ArrayList<Card> wonCards) {
        this.wonCards = wonCards;
    }
}
