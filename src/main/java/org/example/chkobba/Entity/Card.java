package org.example.chkobba.Entity;

public class Card {
    int number;
    CardType type;
    public Card(int number, CardType type) {
        this.number = number;
        this.type = type;
    }

    public CardType getType() {
        return type;
    }

    public void setType(CardType type) {
        this.type = type;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    @Override
    public String toString() {
        return number + " " + type;
    }
}
