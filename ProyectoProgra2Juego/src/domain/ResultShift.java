package domain;

public class ResultShift {

	
	private boolean valid;
	private String message;
	private Shift shift;
	private boolean win;
	private boolean WithOutTry;
	
	public ResultShift(boolean valid, String message, Shift shift, boolean win, boolean withOutTry) {
		super();
		this.valid = valid;
		this.message = message;
		this.shift = shift;
		this.win = win;
		WithOutTry = withOutTry;
	}
	
	public boolean isValid() {
		return valid;
	}
	public void setValid(boolean valid) {
		this.valid = valid;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Shift getShift() {
		return shift;
	}
	public void setShift(Shift shift) {
		this.shift = shift;
	}
	public boolean isWin() {
		return win;
	}
	public void setWin(boolean win) {
		this.win = win;
	}
	public boolean isWithOutTry() {
		return WithOutTry;
	}
	public void setWithOutTry(boolean withOutTry) {
		WithOutTry = withOutTry;
	}

}
