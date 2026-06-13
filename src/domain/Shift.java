package domain;

import java.util.ArrayList;

public class Shift {

	
	private int numTry;
	private Player player;
	private ArrayList<Figure> figuresSelecction;
	private int good;
	private int regular;
	private int wrong;
	
	public Shift(int numTry, Player player) {
		super();
		this.numTry = numTry;
		this.player = player;
		this.figuresSelecction = new ArrayList<>();
		this.good = 0;
		this.regular = 0;
		this.wrong = 0;
	}
	
	public int getNumTry() {
		return numTry;
	}
	public void setNumTry(int numTry) {
		this.numTry = numTry;
	}
	public Player getPlayer() {
		return player;
	}
	public void setPlayer(Player player) {
		this.player = player;
	}
	public ArrayList<Figure> getFiguresSelecction() {
		return figuresSelecction;
	}
	public void setFiguresSelecction(ArrayList<Figure> figuresSelecction) {
		this.figuresSelecction = figuresSelecction;
	}
	public int getGood() {
		return good;
	}
	public void setGood(int good) {
		this.good = good;
	}
	public int getRegular() {
		return regular;
	}
	public void setRegular(int regular) {
		this.regular = regular;
	}
	public int getWrong() {
		return wrong;
	}
	public void setWrong(int wrong) {
		this.wrong = wrong;
	}
	@Override
	public String toString() {
		return "Shift [numTry=" + numTry + ", player=" + player + ", figuresSelecction=" + figuresSelecction + ", good="
				+ good + ", regular=" + regular + ", wrong=" + wrong + "]";
	}
}
