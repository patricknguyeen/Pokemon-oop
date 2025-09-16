package PokemonProject.Storage;

import java.io.IOException;
import java.util.List;

import PokemonProject.Pokemon;

public interface BattleStorage {

    void saveWinner()throws IOException;

    void savePlayerteam()throws IOException;

    String loadWinner()throws IOException;

    List<Pokemon> loadPlayerTeam()throws IOException;

    void loadExpenses();
    
}
