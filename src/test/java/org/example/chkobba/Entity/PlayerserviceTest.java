package org.example.chkobba.Entity;

import org.junit.jupiter.api.Test;
import org.springframework.util.Assert;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;


class PlayerserviceTest {
Playerservice playerservice = new Playerservice();
    @Test
    void refill() {

    }

    @Test
    void scoreUp() {
        Player player= new Player("test",0);
        playerservice.scoreUp(player);
        assertEquals(0, player.getScore());
    }

    @Test
    void cardsWonUpdate() {
    }

    @Test
    void numOfCards2P() {
    }

    @Test
    void sevenDiamonds() {
    }

    @Test
    void diamondsCounter() {
    }

    @Test
    void numOf7and6() {
    }

    @Test
    void countNumber() {
    }

    @Test
    void end2pGame() {
    }

    @Test
    void end4pGame() {
    }
}