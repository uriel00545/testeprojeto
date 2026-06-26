/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.DungeonMaster.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author aluno
 */
public class Personagem {
    private String nome;
    private int hp;
    private int maxHp;
    private List<Skill> skills;

    public Personagem(String nome, int hp) {
        this.nome = nome;
        this.hp = hp;
        this.maxHp = hp;
        
        this.skills = new ArrayList<>();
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
