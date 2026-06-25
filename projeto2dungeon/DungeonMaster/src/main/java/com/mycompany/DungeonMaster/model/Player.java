
package com.mycompany.DungeonMaster.model;

import java.util.ArrayList;
import java.util.List;


public class Player extends Personagem {
    
    private List<Skill> skills = new ArrayList<>();

    public Player(String nome, int hp, int maxHp, List<Skill> skills) {
        super(nome, hp, maxHp, skills);
    }

    @Override
    public String toString() {
        return "Player{" + "skills=" + skills;
    }

}
