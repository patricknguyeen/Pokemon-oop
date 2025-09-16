package PokemonProject.Lagring;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Objects;

import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class CSVBattleLagring implements BattleLagring {

    private final Path path;

    public CSVBattleLagring(Path path) {
        this.path = Objects.requireNonNull(path);
    }

    @Override
    public void saveWinnerHP(String winner, int remainingHP) throws IOException {
        // Lager ny fil hvis den ikke eksisterer fra frø. Appen legger til data i
        // slutten
        try (BufferedWriter writer = Files.newBufferedWriter(this.path, StandardOpenOption.CREATE,
                StandardOpenOption.APPEND)) {
            if (winner == null || remainingHP<=0) {
                throw new IllegalArgumentException("Du må skrive inn vinner og en HP");
            }
            String line = winner + ", " + remainingHP + "\n";
            writer.write(line);
        }
    }

    @Override
    public List<String> loadWinnerHP() throws IOException {

        try (BufferedReader reader = Files.newBufferedReader(this.path)) {
            return reader.lines().map(line -> {

                String[] deler = line.split(",");
                return deler[0] + deler[1];

            }).toList();
        }
    }

    public static void main(String[] args) {
        BattleLagring fil = new CSVBattleLagring(Path.of("BattleLagringFil.csv"));
        try {
            System.out.println(fil.loadWinnerHP());
            //fil.saveWinnerHP("playerTeam",300);
            //System.out.println(fil.loadWinnerHP());

        } catch (IOException e) {
            // Ferdiglagd
            e.printStackTrace();
        }
    }
}
