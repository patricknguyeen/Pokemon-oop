package PokemonProject;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class AttackTest {
    @Test
    public void testValidConstructor(){
        new Attack("Flamethrower", 100);
    }

    @Test
    public void testName(){
        assertThrows(NullPointerException.class, () -> new Attack(null, 0));
    }

    @Test
    public void testDamage(){
        assertThrows(IllegalArgumentException.class, () -> new Attack("Flamethrower", -1));
    }
}

