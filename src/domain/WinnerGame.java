package domain;

import java.util.ArrayList;

public class WinnerGame {

	private String level;
	private String nicknamePlayer1;
	private String nicknamePlayer2;
	private int winnerAttemptNumber;
	private ArrayList<Figure> secretFigures;
	private long duration;

	public WinnerGame() {
		secretFigures = new ArrayList<Figure>();
	}

	public WinnerGame(Game game,int winnerAttemptNumber) {

		this.level = game.getLevel().name();
		this.nicknamePlayer1 = game.getPlayer1().getNickNamePlayer();
		this.nicknamePlayer2 =  game.getPlayer2().getNickNamePlayer();
		this.winnerAttemptNumber = winnerAttemptNumber;
		
		this.secretFigures = secretFigures;
		for(Figure f :game.getFigureSecreat()) {
			this.getSecretFigures().add(f);
		}
		
		
		this.duration = game.getTimeInGame();
	}

	public String getLevel() {
		return level;
	}

	public void setLevel(String level) {
		this.level = level;
	}

	public String getNicknamePlayer1() {
		return nicknamePlayer1;
	}

	public void setNicknamePlayer1(String nicknamePlayer1) {
		this.nicknamePlayer1 = nicknamePlayer1;
	}

	public String getNicknamePlayer2() {
		return nicknamePlayer2;
	}

	public void setNicknamePlayer2(String nicknamePlayer2) {
		this.nicknamePlayer2 = nicknamePlayer2;
	}

	public int getWinnerAttemptNumber() {
		return winnerAttemptNumber;
	}

	public void setWinnerAttemptNumber(int winnerAttemptNumber) {
		this.winnerAttemptNumber = winnerAttemptNumber;
	}

	public ArrayList<Figure> getSecretFigures() {
		return secretFigures;
	}

	public void setSecretFigures(ArrayList<Figure> secretFigures) {
		this.secretFigures = secretFigures;
	}

	public long getDuration() {
		return duration;
	}

	public void setDuration(long duration) {
		this.duration = duration;
	}

	@Override
	public String toString() {
		return "\n Nivel: " + level + 
				"\n Jugador 1: " + nicknamePlayer1 + 
				"\n Jugador 2: " + nicknamePlayer2 +
				"\n Turno ganador: " + winnerAttemptNumber +
				"\n Figuras generadas: " + secretFigures + 
				"\n Duración: " + duration;
	}

}
