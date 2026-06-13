package data;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import domain.Figure;
import domain.Game;
import domain.GameStatistic;

public class FilesFigure {

	

	 private ArrayList<GameStatistic> figures;

	    public FilesFigure() {
	        figures = new ArrayList<GameStatistic>();
	    }

	    public void writeFileJson(String address) {

	        Gson gson = new Gson();

	        try {
	            FileWriter writer = new FileWriter(address);
	            gson.toJson(figures, writer);
	            writer.close();

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    public ArrayList<GameStatistic> readFileJson(String address) {

	        Gson gson = new Gson();
	        File file = new File(address);

	        try {
	            if(file.exists()) {

	                FileReader reader = new FileReader(file);

	                figures = gson.fromJson(reader,
	                        new TypeToken<ArrayList<Figure>>() {}.getType());

	                reader.close();
	            }
	       

	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	        return figures;
	    }
	 // Agregar una partida nueva al archivo sin borrar las anteriores
	    public void agregarPartida(Game game, String address) {
	        readFileJson(address);                              // Cargar las existentes
	        figures.add(new GameStatistic(game)); // Agregar la nueva
	        writeFileJson(address);  
	    	}
} 
