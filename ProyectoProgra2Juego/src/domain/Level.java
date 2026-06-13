package domain;

public enum Level {
	beguinner(5,4,10),
	inter(8,5,12),
	MASTER(10, 6, 14);
	
	private final int allFigure;
	private final int secretFigure;
	private final int tryMax;
	
 Level(int allFigure, int secretFigure, int tryMax) {
		this.allFigure = allFigure;
		this.secretFigure = secretFigure;
		this.tryMax = tryMax;
	}

	public int getAllFigure() {
		return allFigure;
	}

	public int getSecretFigure() {
		return secretFigure;
	}

	public int getTryMax() {
		return tryMax;
	}

}
