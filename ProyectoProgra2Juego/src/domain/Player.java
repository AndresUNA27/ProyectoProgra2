package domain;

public class Player {

	private String namePlayer;
	private String idPlayer;
	private String nickNamePlayer;
	private String nacionalityPlayer;
	
	public Player(String namePlayer, String idPlayer, String nickNamePlayer, String nacionalityPlayer) {
		super();
		this.namePlayer = namePlayer;
		this.idPlayer = idPlayer;
		this.nickNamePlayer = nickNamePlayer;
		this.nacionalityPlayer = nacionalityPlayer;
	}
	
	public String getNamePlayer() {
		return namePlayer;
	}
	public void setNamePlayer(String namePlayer) {
		this.namePlayer = namePlayer;
	}
	public String getIdPlayer() {
		return idPlayer;
	}
	public void setIdPlayer(String idPlayer) {
		this.idPlayer = idPlayer;
	}
	public String getNickNamePlayer() {
		return nickNamePlayer;
	}
	public void setNickNamePlayer(String nickNamePlayer) {
		this.nickNamePlayer = nickNamePlayer;
	}
	public String getNacionalityPlayer() {
		return nacionalityPlayer;
	}
	public void setNacionalityPlayer(String nacionalityPlayer) {
		this.nacionalityPlayer = nacionalityPlayer;
	}
	@Override
	public String toString() {
		return "Player [namePlayer=" + namePlayer + ", idPlayer=" + idPlayer + ", nickNamePlayer=" + nickNamePlayer
				+ ", nacionalityPlayer=" + nacionalityPlayer + "]";
	}

}
