package PokemonProject;

import java.io.IOException;
import java.nio.file.Path;

import PokemonProject.Lagring.CSVBattleLagring;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class PokemonProjectController {

    @FXML
    private Label angrep1Label;

    @FXML
    private Label angrep2Label;

    @FXML
    private Label angrep3Label;

    @FXML
    private Label angrep4Label;

    @FXML
    private Button startBattleButton;

    @FXML
    private ImageView currentPokemonImage;

    @FXML
    private ImageView pokemonBossImage;

    @FXML
    private Label currentPokemonName;

    @FXML
    private Label currentPokemonHP;

    @FXML 
    private Label pokemonBossName;

    @FXML
    private Label pokemonBossHP;


    private Battle battle;
    private boolean battleStarta = false;

    @FXML
    public void startBattle() throws IOException {
        startBattleButton.setVisible(false); // fjerner knapp

        battleStarta = true;
        battle = new Battle();

        //Skriver ut tidligere resultater
        CSVBattleLagring fil = new CSVBattleLagring(Path.of("BattleLagringFil.csv"));

        System.out.println("Tidligere vinnere og gjenværene HP:" + fil.loadWinnerHP());
        System.out.println("Mathcen er i gang!");

        // Lager den første pokemon grafisk med navn og angrep
        if (battle.getCurrentPokemon().getName() == "Charizard") {
            System.out.println("Bytter til Charizard");
            switchToCharizard();
        }
        if (battle.getCurrentPokemon().getName() == "Blastoise") {
            System.out.println("Bytter til Blastoise");
            switchToBlastoise();
        }
        if (battle.getCurrentPokemon().getName() == "Venusaur") {
            System.out.println("Bytter til Venusaur");
            switchToVenusaur();
        }
        oppdaterAngrep();

        // Lager bossen grafisk med navn
        Image image = new Image(getClass().getResourceAsStream("/PokemonProject/Bilder/SnorlaxBack.png"));
        pokemonBossImage.setImage(image);
        pokemonBossName.setText(battle.getPokemonBoss().getName());

        //Viser HP til begge
        oppdaterHP();

        System.out.println("Velg et angrep");
    }

    public void oppdaterAngrep() {
        if (currentPokemonImage != null) {
            angrep1Label.setText(battle.getCurrentPokemon().getAttacks().get(0).getName());
            angrep2Label.setText(battle.getCurrentPokemon().getAttacks().get(1).getName());
            angrep3Label.setText(battle.getCurrentPokemon().getAttacks().get(2).getName());
            angrep4Label.setText(battle.getCurrentPokemon().getAttacks().get(3).getName());
        }

    }

    public void oppdaterHP() {
        // currentPokemon: Hvis HP mindre enn null vises bare 0 grafisk
        if (battle.getCurrentPokemon().getHP() < 0) {
            currentPokemonHP.setText("0 hp");
        }
        // currentPokemon: Oppdater grafisk HP
        else {
            currentPokemonHP.setText(Integer.toString(battle.getCurrentPokemon().getHP()) + "hp");
        }

        //Boss: hvis HP<0 vises 0 grafisk
        if (battle.getPokemonBoss().getHP()<0) {
            pokemonBossHP.setText("0 hp");
        }
        else{
            pokemonBossHP.setText(Integer.toString(battle.getPokemonBoss().getHP()) + "hp");
        }
    }

    // Kode som utføres hver gang et angrep blir brukt
    public void angrepslogikk(int angrepNr) throws IOException {

        // Hvis kampen ikke har startet
        if (!battleStarta) {
            System.out.println("Start matchen først");
            return;
        }

        // Vil ikke utføre noe kode dersom match over
        if (battle.getmatchOver()) {
            return;
        }

        // Kaller attack metoden på bossen
        battle.getCurrentPokemon().attack(battle.getPokemonBoss(),
                battle.getCurrentPokemon().getAttacks().get(angrepNr - 1));

        // Skriver ut HP til logg
        System.out.println(battle.getCurrentPokemon().getHP() + " boss:" + battle.getPokemonBoss().getHP());

        // Hvis boss er død
        if (battle.getPokemonBoss().PokemondDead()) {
            battle.setMatchOver(true);
            oppdaterHP();
            pokemonBossImage.setImage(null);

            //Kaller end battle slik at vinneren blir lagret
            battle.endBattle(battle.getCurrentPokemon());
            return;
        }

        // Bossen angriper tilbake med tilfeldig angrep
        battle.pokemonBossAttack();

        // Hvis current Pokemon er død
        if (battle.getCurrentPokemon().PokemondDead()) {
            battle.nextPokemon(); // Vil også avslutte kampen om alle currentPokemon er død

            if (battle.getmatchOver()) {

                Platform.runLater(() -> {
                    // Kode som skal kjøres på JavaFX-threaden
                    currentPokemonImage.setImage(null);
                });
                oppdaterHP();
                return;

            }

            oppdaterHP();
            oppdaterAngrep();

            if (battle.getCurrentPokemon().getName() == "Charizard") {
                // Bytter bilde til Charizard
                switchToCharizard();

            }

            if (battle.getCurrentPokemon().getName() == "Blastoise") {
                // Bytter bilde til blastoise
                switchToBlastoise();

            }

            if (battle.getCurrentPokemon().getName() == "Venusaur") {
                // Bytter bilde til Venusaur
                switchToVenusaur();

            }
        }

        // Oppdaterer alles HP
        oppdaterHP();

        // Skriver ut begges HP til logg
        System.out.println(battle.getCurrentPokemon().getHP() + " boss:" + battle.getPokemonBoss().getHP());

    }

    public void angrep1() throws IOException {
        angrepslogikk(1);
    }

    public void angrep2() throws IOException {
        angrepslogikk(2);
    }

    public void angrep3() throws IOException {
        angrepslogikk(3);
    }

    public void angrep4() throws IOException {
        angrepslogikk(4);
    }

    // Metode som kalles når du vil bytte currentPokemon-Bildet
    public void switchToVenusaur() {
        Image image = new Image(getClass().getResourceAsStream("/PokemonProject/Bilder/VenusaurBack.png"));
        currentPokemonImage.setImage(image);

        // Bytter navn til Venusaur
        currentPokemonName.setText("Venusaur");
    }

    public void switchToBlastoise() {
        Image image = new Image(getClass().getResourceAsStream("/PokemonProject/Bilder/BlastoiseBack.png"));
        currentPokemonImage.setImage(image);

        // Bytter navn til blastoise
        currentPokemonName.setText("Blastoise");

    }

    public void switchToCharizard() {
        Image image = new Image(getClass().getResourceAsStream("/PokemonProject/Bilder/charizardBack.png"));
        currentPokemonImage.setImage(image);

        //Bytter navn til charizard
        currentPokemonName.setText(battle.getCurrentPokemon().getName());
    }

}
