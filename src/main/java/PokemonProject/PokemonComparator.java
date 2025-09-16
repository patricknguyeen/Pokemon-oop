package PokemonProject;

import java.util.Comparator;

public class PokemonComparator implements Comparator<Pokemon> {

    // Sorteres så mest HP kommer sist i playerTeam
    @Override
    public int compare(Pokemon pokemon1, Pokemon pokemon2) {
        return pokemon1.getHP()-pokemon2.getHP();
    }
    
}
