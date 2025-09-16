package PokemonProject;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import PokemonProject.Lagring.CSVBattleLagring;

//comparator som gir stats etter match med dmgDealt og angrep gjort
// Lagre i fil higscore på antall angrep 
//Vise leaderboard før start
//Velge pokemon?

public class Battle {
    private List<Pokemon> playerTeam;
    private Pokemon pokemonBoss;
    private Pokemon currentPokemon;
    private String winner;
    private int tilfeldigTall;
    private boolean matchOver = false;
    
    public Battle(){
        this.playerTeam = new ArrayList<>();
        this.playerTeam.add(new Charizard(300));
        this.playerTeam.add(new Blastoise(350));
        this.playerTeam.add(new Venusaur(220));

        Collections.sort(playerTeam, new PokemonComparator());
        this.currentPokemon = playerTeam.get(0);
        this.pokemonBoss = new Elias(1000);
        
    }

    //Angrep bossen bruker som er tilfeldig generert (kaller på attack metoden)
    Random random = new Random();
    public void pokemonBossAttack(){
        tilfeldigTall = random.nextInt(4);
        this.pokemonBoss.attack(currentPokemon, pokemonBoss.getAttacks().get(tilfeldigTall));
    }

    //Metode for å kalle neste pokemon eller avslutte kampen
    private int index = 1;
    public void nextPokemon() throws IOException{
        //Minst 1 pokemon i playerTeam som lever
        if(index<playerTeam.size()){
            this.currentPokemon = playerTeam.get(index);
            index++;
        }
        //Bossen vant
        else {
            endBattle(pokemonBoss);
            matchOver = true;
        }
    }

    public void endBattle(Pokemon winner) throws IOException{
        System.out.println("Kampen er over " + winner.getName() + " vant!");
        this.winner = winner.getName();

        //Skriver til fil og lagrer resultater
        CSVBattleLagring fil = new CSVBattleLagring(Path.of("BattleLagringFil.csv"));
        
        fil.saveWinnerHP(winner.getName(), winner.getHP());
        System.out.println("Lagret til fil");
    }

    public List<Pokemon> getPlayerTeam() {
        return playerTeam;
    }

    public Pokemon getPokemonBoss() {
        return pokemonBoss;
    }

    public Pokemon getCurrentPokemon() {
        return currentPokemon;
    }

    public String getWinner(){
        return this.winner;
    }

    public boolean getmatchOver(){
        return this.matchOver;
    }

    public void setMatchOver(boolean matchOver){
        this.matchOver = matchOver;
    }




    public static void main(String[] args) {
        Battle battle = new Battle();
        for(Pokemon pokemon: battle.playerTeam){
            System.out.println(pokemon.getName());
        }
    }

}
