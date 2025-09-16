package PokemonProject.Storage;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

import PokemonProject.Pokemon;

public class CSVBattleStorage implements BattleStorage{

    private final Path path;

    public CSVBattleStorage(Path path){
        this.path = Objects.requireNonNull(path);
    }

    @Override
    public void saveWinner()throws IOException{
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'saveWinner'");
    }

    @Override
    public void savePlayerteam()throws IOException{
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'savePlayerteam'");
    }

    @Override
    public String loadWinner()throws IOException{
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'loadWinner'");
    }

    @Override
    public List<Pokemon> loadPlayerTeam()throws IOException{
        try(BufferedReader reader = Files.newBufferedReader(this.path)){
            reader.lines().map(line ->{
                System.out.println(line);
                return line;
            }).toList();
        }
        return null;
    }

    @Override
    public void loadExpenses() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'loadExpenses'");
    }

    public static void main(String[] args) {

        System.out.println("HALLO");
        /*BattleStorage storage = new CSVBattleStorage(Path.of("test.csv"));
        try {
            storage.loadPlayerTeam();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }*/
    }
}
