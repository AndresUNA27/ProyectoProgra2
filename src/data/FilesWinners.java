

package data;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import domain.Game;
import domain.Shift;
import domain.WinnerGame;

public class FilesWinners {

    private ArrayList<WinnerGame> winners;

    public FilesWinners() {
        winners = new ArrayList<>();
    }

    public void writeFileJson(String address) {
        Gson gson = new Gson();
        try {
            FileWriter writer = new FileWriter(address);
            gson.toJson(winners, writer);
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<WinnerGame> readFileJson(String address) {
        Gson gson = new Gson();
        File file = new File(address);
        try {
            if (file.exists()) {
                FileReader reader = new FileReader(file);
                winners = gson.fromJson(reader,
                        new TypeToken<ArrayList<WinnerGame>>() {}.getType());
                reader.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return winners;
    }

    // Agrega un winner solo si ganó antes del turno 5
    public void agregarSiEsWinner(Game partida, String address) {
        if (partida.getShifts() == null) return;

        // Contar cuántos turnos jugó el ganador
        int turnosDelGanador = 0;
        String nicknameGanador = partida.getWinner().getNickNamePlayer();

        for (Shift t : partida.getShifts()) {
            if (t.getPlayer().getNickNamePlayer().equals(nicknameGanador)) {
                turnosDelGanador++;
            }
        }

        // Solo guardar si ganó antes del turno 5 (1, 2, 3 o 4)
        if (turnosDelGanador >= 5) return;

        readFileJson(address);                                         // Cargar existentes
        winners.add(new WinnerGame(partida, turnosDelGanador));            // Agregar nuevo
        ordenarPorDuracion();                                          // Ordenar
        writeFileJson(address);                                        // Guardar
    }

    // Bubble sort ascendente por duración
    private void ordenarPorDuracion() {
        int n = winners.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (winners.get(j).getDuration() > winners.get(j + 1).getDuration()) {
                	WinnerGame temp      = winners.get(j);
                    winners.set(j,   winners.get(j + 1));
                    winners.set(j + 1, temp);
                }
            }
        }
    }
}