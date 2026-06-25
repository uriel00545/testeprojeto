
package com.mycompany.DungeonMaster.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author jaeau
 */
public abstract class Personagem {
    private String nome;
    private int hp;
    private int maxHp;
    private List<Skill> skills = new ArrayList();
    
    
   

    public boolean Tavivo() {
        return hp > 0;
    }

    public Personagem(String nome, int hp, int maxHp,
    List<Skill> skills) {
        this.nome = nome;
        this.hp = hp;
        this.maxHp = maxHp;
        this.skills = skills;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public void setMaxHp(int maxHp) {
        this.maxHp = maxHp;
    }

    public List<Skill> getSkills() {
        return skills;
    }

    public void setSkills(List<Skill> skills) {
        this.skills = skills;
    }

   
    
}
