package domain;

import java.util.ArrayList;

public class GameStatistic {

    private String level;
    private Player player1;
    private Player player2;
    private String secretFigures;
    private ArrayList<Shift> attempts;
    private String winner;
    private long duration;

    public GameStatistic() {
        attempts = new ArrayList<Shift>();
    }

    public GameStatistic(Game game) {

        this.level = game.getLevel().name();
        this.player1 = game.getPlayer1();
        this.player2 = game.getPlayer2();
        this.secretFigures = game.getResult();
        this.winner = game.getWinner() !=null
        		? game.getWinner().getNickNamePlayer()
                        : "Ninguno";
        this.duration = game.getTimeInGame();
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public Player getPlayer1() {
        return player1;
    }

    public void setPlayer1(Player player1) {
        this.player1 = player1;
    }

    public Player getPlayer2() {
        return player2;
    }

    public void setPlayer2(Player player2) {
        this.player2 = player2;
    }

    public String getSecretFigures() {
        return secretFigures;
    }

    public void setSecretFigures(String secretFigures) {
        this.secretFigures = secretFigures;
    }

    public ArrayList<Shift> getAttempts() {
        return attempts;
    }

    public void setAttempts(ArrayList<Shift> attempts) {
        this.attempts = attempts;
    }

    public String isWinner() {
        return winner;
    }

    public void setWinner(String winner) {
        this.winner = winner;
    }

    public long getDuration() {
        return duration;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    @Override
    public String toString() {
        return "\n Nivel: " + level
             + "\n Jugador 1: " + player1
             + "\n Jugador 2: " + player2
             + "\n Resultado: " + winner
             + "\n Duración: " + duration;
    }
}