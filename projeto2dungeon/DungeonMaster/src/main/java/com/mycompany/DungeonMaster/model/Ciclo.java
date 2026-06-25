package com.mycompany.DungeonMaster.model;

import java.util.ArrayList;
import java.util.List;

public class Ciclo {

    private int waveAtual = 1;

    public Ciclo() {}

    public boolean isBossWave() {
        return waveAtual % 5 == 0;
    }

       public Boss criaBoss() {
    
    int multiplier = (waveAtual / 5) - 1;
    if (multiplier < 0) multiplier = 0;
    
    int hp  = (int) (200 * Math.pow(1.30, multiplier));
    int atk = (int) (15  * Math.pow(1.20, multiplier));
    
    Skill ataque = new Skill(
    "Golpe Pesado", atk, 5, 2,
    Skilltype.ATTACK, DamageType.BLUNT
    );
    
    Skill defesa = new Skill(
    "Barreira", 0, 3, 1,
    Skilltype.DEFENSE, DamageType.BLUNT
    );
    
    Boss boss = new Boss(
    new BasicAi(), "boss", 100, 100,       
    new ArrayList<>(List.of(ataque, defesa))
    );
    
    boss.setNome("Boss - Wave " + waveAtual);
    boss.setMaxHp(hp);
    boss.setHp(hp);
    
    return boss;
    }
    
    public List<Inimigo> criaInimigos() {
    
    int count = 1 + (waveAtual / 3);
    
    List<Inimigo> lista = new ArrayList<>();
    
    for (int i = 0; i < count; i++) {
    
    int hp  = (int) (40 * Math.pow(1.10, waveAtual - 1));
    int atk = (int) (8  * Math.pow(1.08, waveAtual - 1));
    
    Skill ataque = new Skill(
    "Ataque " + (i + 1), atk, 3, 1,
    Skilltype.ATTACK, DamageType.SLASH
    );
    
    Skill defesa = new Skill(
    "Defesa " + (i + 1), 0, 2, 1,
    Skilltype.DEFENSE, DamageType.SLASH
    );
    
    Inimigo ini = new Inimigo(
    new BasicAi(),
            "inimigo 1",
            100,
            100,
           
    new ArrayList<>(List.of(ataque, defesa))
    );
    
    ini.setNome("Inimigo1 " + (i + 1));
    ini.setMaxHp(100);
    ini.setHp(100);
    
    lista.add(ini);
    }
    
    return lista;
    }

    public void avancarWave() {
        waveAtual++;
    }

    public int getWaveAtual() {
        return waveAtual;
    }

    public void setWaveAtual(int waveAtual) {
        this.waveAtual = waveAtual;
    }
}