package PokemonProject.Lagring;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CSVBattleLagringTest {

    private CSVBattleLagring lagring;
    private final Path testPath = Path.of("testBattleLagring.csv");

    @BeforeEach
    public void setUp() throws IOException{
        Files.deleteIfExists(testPath); //Sletter filen hvis den eksisterer fra før
        lagring = new CSVBattleLagring(testPath);
    }

    @Test
    public void testSaveWinner() throws IOException{

        lagring.saveWinnerHP("playerTeam", 300);
        lagring.saveWinnerHP("playerTeam", 100);
        List<String> winnerHPList = Files.readAllLines(testPath);
        System.out.println(winnerHPList + "lol");
        assertEquals("playerTeam, 300", winnerHPList.get(0));
    }   

    @Test
    public void testSaveWinnerInvalidInput(){
        assertThrows(IllegalArgumentException.class,() -> lagring.saveWinnerHP(null, 20)); 
        assertThrows(IllegalArgumentException.class,() -> lagring.saveWinnerHP("PlayerTeam", -1));
    }

    @Test
    public void testLoadWinenr() throws IOException{
        lagring.saveWinnerHP("playerTeam", 123);
        System.out.println(lagring.loadWinnerHP());
        assertEquals(lagring.loadWinnerHP().get(0), "playerTeam 123");
    }
}
