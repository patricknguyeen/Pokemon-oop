package PokemonProject;

public class Venusaur extends Pokemon{

    public Venusaur(int HP) {
        super("Venusaur", HP);
        
        this.attacks.add(new Attack("Solar Beam", 35));
        this.attacks.add(new Attack("Vine Whip", 25));
        this.attacks.add(new Attack("Petal Blizzard", 30));
        this.attacks.add(new Attack("Poison Powder", 15));
    } 
}
