package org.example.chkobba.Entity;

public enum CardType {

    DIAMOND, HEART, CLUB, SPADE;

    @Override
    public String toString() {
        return switch (this) {
            case DIAMOND -> "♦";
            case HEART -> "♥";
            case SPADE -> "♠";
            case CLUB -> "♣";
        };
    }
}
