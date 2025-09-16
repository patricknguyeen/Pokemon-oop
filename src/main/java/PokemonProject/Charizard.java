package PokemonProject;

public class Charizard extends Pokemon{

    public Charizard(int HP) {

        super("Charizard", HP);
        this.attacks.add(new Attack("Dragon claw", 20));
        this.attacks.add(new Attack("Scratch", 10));
        this.attacks.add(new Attack("Inferno", 100));
        this.attacks.add(new Attack("Heat wave", 5));
        
    }

}
