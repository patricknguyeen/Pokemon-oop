package PokemonProject;

public class Blastoise extends Pokemon{

    public Blastoise(int HP) {
        super("Blastoise", HP);
        
        this.attacks.add(new Attack("Hydro Pump", 30));
        this.attacks.add(new Attack("Aqua Tail", 25));
        this.attacks.add(new Attack("Skull Bash", 35));
        this.attacks.add(new Attack("Water Pulse", 20));
    }
    
}
