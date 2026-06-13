package domain;

import java.util.ArrayList;

public class Game {

	
	private Level level;
	private Player player1;
	private Player player2;
	private ArrayList<Figure> figureAvailable;
	private ArrayList<Figure> figureSecreat;
	private ArrayList<Shift> shifts;
	private Player winner;
	private String result;
	private long timeInGame;
	private long timeBigginer;
	
	
	public Game(Level level, Player player1, Player player2) {
		super();
		this.level = level;
		this.player1 = player1;
		this.player2 = player2;
		this.figureAvailable = new ArrayList<>();
		this.figureSecreat =  new ArrayList<>();
		this.shifts =  new ArrayList<>();
		this.winner = null;
		this.result = "";
		this.timeInGame = 0;
		this.timeBigginer = System.currentTimeMillis();
	}
	
	
	public String getResult() {
		return result;
	}


	public void setResult(String result) {
		this.result = result;
	}


	public Level getLevel() {
		return level;
	}
	public void setLevel(Level level) {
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
	public ArrayList<Figure> getFigureAvailable() {
		return figureAvailable;
	}
	public void setFigureAvailable(ArrayList<Figure> figureAvailable) {
		this.figureAvailable = figureAvailable;
	}
	public ArrayList<Figure> getFigureSecreat() {
		return figureSecreat;
	}
	public void setFigureSecreat(ArrayList<Figure> figureSecreat) {
		this.figureSecreat = figureSecreat;
	}
	public ArrayList<Shift> getShifts() {
		return shifts;
	}
	public void setShifts(ArrayList<Shift> shifts) {
		this.shifts = shifts;
	}
	public Player getWinner() {
		return winner;
	}
	public void setWinner(Player winner) {
		this.winner = winner;
	}
	public long getTimeInGame() {
		return timeInGame;
	}
	public void setTimeInGame(long timeInGame) {
		this.timeInGame = timeInGame;
	}
	public long getTimeBigginer() {
		return timeBigginer;
	}
	public void setTimeBigginer(long timeBigginer) {
		this.timeBigginer = timeBigginer;
	}
	public void  addShift(Shift pShift) {
		 shifts.add(pShift);
	}
	 public void finalTime() {
	        this.timeInGame = (System.currentTimeMillis() - timeBigginer) / 1000;
	    }
	 
	 public Player getPlayerActually() {
	        int shiftActually = shifts.size() + 1;
	        
	        if(shiftActually % 2 !=0) {
	        	return player1;
	        }else {
	        	return player2;
	        }
	        
   }
	 
}
