package domain;

public class Figure {

	
	private int idFigure;
	private String nameFigure;
	private String simboFigure;
	
	public Figure(int idFigure, String nameFigure, String simboFigure) {
		super();
		this.idFigure = idFigure;
		this.nameFigure = nameFigure;
		this.simboFigure = simboFigure;
	}
	
	public int getIdFigure() {
		return idFigure;
	}
	public void setIdFigure(int idFigure) {
		this.idFigure = idFigure;
	}
	public String getNameFigure() {
		return nameFigure;
	}
	public void setNameFigure(String nameFigure) {
		this.nameFigure = nameFigure;
	}
	public String getSimboFigure() {
		return simboFigure;
	}
	public void setSimboFigure(String simboFigure) {
		this.simboFigure = simboFigure;
	}
	@Override
	public String toString() {
		return "Figure [idFigure=" + idFigure + ", nameFigure=" + nameFigure + ", simboFigure=" + simboFigure + "]";
	}

}
