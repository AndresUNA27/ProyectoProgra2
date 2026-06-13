package busisness;

import java.util.ArrayList;
import java.util.Random;

import domain.Figure;
import domain.Game;
import domain.Level;
import domain.Player;
import domain.ResultShift;
import domain.Shift;

public class AllLogicGame {

	public AllLogicGame() {
	}
	
	public void getGame() {
		
		
	}
	
	public ArrayList<Figure> getAllFigure(){
		ArrayList<Figure> allFigure = new ArrayList<>();
		allFigure.add(new Figure(1, "Fantasma",    "👻"));
		allFigure.add(new Figure(2, "Ojo",         "👁️"));
		allFigure.add(new Figure(3, "Espiral",     "🌀"));
		allFigure.add(new Figure(4, "Aguila",      "🦅"));
		allFigure.add(new Figure(5, "Cruz",        "✝️"));
		allFigure.add(new Figure(6, "Estrella",    "⭐"));
		allFigure.add(new Figure(7, "Rayo",        "⚡"));
		allFigure.add(new Figure(8, "Luna",        "🌙"));
		allFigure.add(new Figure(9, "Fuego",       "🔥"));
		allFigure.add(new Figure(10,"Calavera",    "💀"));
		return allFigure;
		
	}
	
	public ArrayList<Figure> getFigureByLevel(Level level){
		ArrayList<Figure> allFigure = getAllFigure();
		ArrayList<Figure> figureByLevel = new ArrayList<Figure>();
		for (int i = 0; i < level.getAllFigure() ; i++) {
			figureByLevel.add(allFigure.get(i));
		}
		return figureByLevel;
	}
	
	 public ArrayList<Figure> generateFigureSecrete(Level level, ArrayList<Figure> available) {
	        ArrayList<Figure> secreate = new ArrayList<>();
	        Random random = new Random();
	        int cantidad = level.getSecretFigure();

	        for (int i = 0; i < cantidad; i++) {
	            int index = random.nextInt(available.size());
	            secreate.add(available.get(index));
	        }
	        return secreate;
	    }
	 public Game gameStart(Level level, Player player1, Player player2) {
		Game game = new Game (level,player1,player2);
		 ArrayList<Figure> available = getFigureByLevel(level);
		 
		ArrayList<Figure> secreat = generateFigureSecrete(level, available);
		game.setFigureSecreat(secreat);
		 return game;
	 }
	 
	 public boolean seleccionComplet(ArrayList<Figure> selecction, Level level) {
	        if (selecction == null) return false;
	        if (selecction.size() != level.getSecretFigure()) return false;
	        for (Figure f : selecction) {
	            if (f == null) return false;
	        }
	        return true;
	    }
	 public Shift shiftOfTheGame(ArrayList<Figure> secreatGames,ArrayList<Figure> selectionPlayer,int numTry,Player player) {
		 Shift shift = new Shift(numTry, player);
		 int totally = secreatGames.size();
		 int goods = 0;
		 int regulars =  0;
		 boolean[] secreatUss = new boolean[totally];
		 boolean[] tryUss = new boolean[totally];
		 
		 //sacando las buenas 
		 for (int i = 0; i < totally; i++) {
			if(selectionPlayer.get(i).equals(secreatGames.get(i))) {
				goods ++;
				secreatUss[i]= true;
				tryUss[i] = true;
				break;
				}
			
			}
		 for (int i = 0; i < totally; i++) {
			 if(!secreatUss[i]) {
				 for (int j = 0; j < totally; j++) {
					 if(!tryUss[j]) {
						 if(selectionPlayer.get(i).equals(secreatGames.get(i))) {
							 regulars ++;
							 secreatUss[i]= true;
								tryUss[i] = true;
								break;
						 }
					 }
				 }
			 }
		 }
		 
		 int wrong = totally - goods - regulars;
		 shift.setGood(goods);
		 shift.setWrong(wrong);
		 shift.setRegular(regulars);
		 
		 return shift;
		 
		 
	 }
	 public boolean isWinner(Shift shift, Level level) {
		 if(shift.getGood()==level.getSecretFigure()){
			 return true;
		 }
		 return false;
	 }
	public boolean tryMax(Game game) {
		if(game.getShifts().size()>= game.getLevel().getTryMax()) {
			return true;
		}
		return false;
	}
	
	public Player getPlayerInTheShift(Game game){
		 int nexPlayer = game.getShifts().size() + 1;
		 if(nexPlayer % 2 !=0) {
			return game.getPlayer1();
		 }else {
			 return game.getPlayer2();
		 }
	}
	 public ResultShift procesarTurno(Game game, ArrayList<Figure> seleccion) {

	        Level level = game.getLevel();
	        Player PlayerActual = getPlayerInTheShift(game);

	        // Validar que la selección esté completa
	        if (!seleccionComplet(seleccion, level)) {
	            return new ResultShift(false, "Debes llenar todas las posiciones.", null, false, false);
	        }

	        // Evaluar las figuras
	        int numeroTurno = game.getShifts().size() + 1;
	        Shift shiftActually = shiftOfTheGame( seleccion, game.getFigureSecreat(),numeroTurno, PlayerActual);

	        // Registrar el turno en la partida
	        game.addShift(shiftActually);

	        // ¿Ganó?
	        if (isWinner(shiftActually, level)) {
	            game.setWinner(PlayerActual);
	            game.setResult("Ganó");
	            game.finalizarTiempo();
	            return new ResultShift(true, "¡" + PlayerActual.getNickNamePlayer() + " ganó!", shiftActually, true, false);
	        }

	        // ¿Se acabaron los intentos?
	        if (tryMax(game)) {
	            game.setResult("Perdio");
	            game.finalizarTiempo();
	            return new ResultShift(true, "¡Sin más intentos! Nadie ganó.", shiftActually, false, true);
	        }

	        // Juego continúa
	        Player nexPlayer = getPlayerInTheShift(game);
	        return new ResultShift(true, "Turno de " + nexPlayer.getNickNamePlayer(), shiftActually, false, false);
	    }
}
