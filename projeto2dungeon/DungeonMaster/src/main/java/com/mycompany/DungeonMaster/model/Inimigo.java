
package com.mycompany.DungeonMaster.model;

import java.util.List;



public class Inimigo extends Personagem{
    private EnemyAi ai;

    public Inimigo(EnemyAi ai, String nome, int hp, int maxHp, List<Skill> skills) {
        super(nome, hp, maxHp, skills);
        this.ai = ai;
    }

    

    public EnemyAi getAi() {
        return ai;
    }

    public void setAi(EnemyAi ai) {
        this.ai = ai;
    }
   

    

    
    
}
