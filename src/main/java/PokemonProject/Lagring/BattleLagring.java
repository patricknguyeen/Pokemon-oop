package PokemonProject.Lagring;

import java.io.IOException;
import java.util.List;

public interface BattleLagring {

    void saveWinnerHP(String winner, int remainingHP)throws IOException;

    List<String> loadWinnerHP()throws IOException;
}
