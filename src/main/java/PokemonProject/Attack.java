package PokemonProject;

import java.util.Objects;

public class Attack {
    private final String name;
    private final int damage;

    /**
     * 
     * @param name Navnet på angrepet
     * @param damage Antall skade (HP) angrepet gjør
     */

    public Attack(String name, int damage){
        this.name = Objects.requireNonNull(name);

        if (damage<0) {
            throw new IllegalArgumentException();
        }
        this.damage = damage;
    }

    public String getName() {
        return name;
    }

    public int getDamage() {
        return damage;
    }

}
