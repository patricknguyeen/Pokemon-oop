package PokemonProject;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Pokemon { 
    private String name;
    private int HP;
    protected List<Attack> attacks;

    public Pokemon(String name, int HP){
        this.name = Objects.requireNonNull(name);
        this.HP = HP;
        this.attacks = new ArrayList<>();
    }

    public String getName() {
        return this.name;
    }

    public int getHP() {
        return this.HP;
    }

    public void attack(Pokemon target, Attack attack) {
        //Trekker fra HP til motstående part
        target.takeDamage(attack);

        //Skriver ut hva som brukes og hvor mye damage som blir gjort
        System.out.println(this.getName() + " used " + attack.getName() + " and dealt " + attack.getDamage() + " dmg");
    }

    public void takeDamage(Attack attack) {
        this.HP = this.HP-attack.getDamage();
    }

    public List<Attack> getAttacks() {
        return this.attacks;
    }

    public boolean PokemondDead(){
        if (this.getHP()<=0) {
            System.out.println(this.getName() + " Died");
            return true;
        }
        return false;
    }
}
