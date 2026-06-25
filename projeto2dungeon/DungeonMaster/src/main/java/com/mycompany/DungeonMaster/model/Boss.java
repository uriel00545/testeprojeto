package com.mycompany.DungeonMaster.model;

import java.util.List;

public class Boss extends Inimigo {

    public Boss(EnemyAi ai, String nome, int hp, int maxHp, List<Skill> skills) {
        super(ai, nome, hp, maxHp, skills);
    }

    

    /** HP multiplicado por fator para tornar boss mais resistente
     * @param maxHp */
    @Override
    public void setMaxHp(int maxHp) {
        super.setMaxHp(maxHp);
    }
}
