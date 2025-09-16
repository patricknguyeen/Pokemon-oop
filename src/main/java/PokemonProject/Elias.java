package PokemonProject;

public class Elias extends Pokemon{

    public Elias(int HP) {
        
        super("Elias", HP);   
        this.attacks.add(new Attack("Eat", 20));
        this.attacks.add(new Attack("Lick", 10));
        this.attacks.add(new Attack("Hyperbeam", 100));
        this.attacks.add(new Attack("Sleep", 5));

    }

    public static void main(String[] args) {
       Elias elias1 = new Elias(1000);
       System.out.println(elias1.getAttacks().get(1).getDamage()); 
    }
}
