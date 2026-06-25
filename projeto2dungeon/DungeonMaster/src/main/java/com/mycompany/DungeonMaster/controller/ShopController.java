package com.mycompany.DungeonMaster.controller;

import com.mycompany.DungeonMaster.dao.playerDAO;
import com.mycompany.DungeonMaster.model.GameState;
import com.mycompany.DungeonMaster.model.Progressao;
import com.mycompany.DungeonMaster.util.Navegar;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ShopController {

    @FXML private Label lblPontos;
    @FXML private Label lblFeedback;

    // Níveis máximos por upgrade
    private static final int MAX_NIVEL = 3;

    @FXML
    public void initialize() {
        atualizar();
    }

    private void atualizar() {
        GameState gs = GameState.getInstance();
        if (lblPontos != null)
            lblPontos.setText("Pontos disponíveis: " + gs.getProgressao().getPontos());
    }

    private void comprar(String tipo, Runnable aplicar) {
        GameState gs = GameState.getInstance();
        Progressao prog = gs.getProgressao();
        if (prog.gastarPonto()) {
            aplicar.run();
            playerDAO.salvarUpgrade(gs.getNomeJogador(), tipo, 1);
            if (lblFeedback != null) lblFeedback.setText("✅ " + tipo + " melhorado!");
            atualizar();
        } else {
            if (lblFeedback != null) lblFeedback.setText("❌ Pontos insuficientes!");
        }
    }

    @FXML
    private void upgradeVida() {
        comprar("vida", () -> {
            GameState gs = GameState.getInstance();
            if (gs.getProgressao().getVidaNivel() < MAX_NIVEL) {
                gs.getPlayer().setMaxHp(gs.getPlayer().getMaxHp() + 20);
                gs.getPlayer().setHp(gs.getPlayer().getHp() + 20);
                gs.getProgressao().setVidaNivel(gs.getProgressao().getVidaNivel() + 1);
            }
        });
    }

    @FXML
    private void upgradeDano() {
        comprar("dano", () -> {
            GameState gs = GameState.getInstance();
            if (gs.getProgressao().getDanoNivel() < MAX_NIVEL) {
                // aumenta basePower de todas as skills de ataque
                gs.getPlayer().getSkills().stream()
                    .filter(s -> s.getTipo().name().equals("ATTACK"))
                    .forEach(s -> s.setBasePower(s.getBasePower() + 3));
                gs.getProgressao().setDanoNivel(gs.getProgressao().getDanoNivel() + 1);
            }
        });
    }

    @FXML
    private void upgradeClash() {
        comprar("clash", () -> {
            GameState gs = GameState.getInstance();
            if (gs.getProgressao().getClashNivel() < MAX_NIVEL) {
                // aumenta coinPower de todas as skills
                gs.getPlayer().getSkills()
                    .forEach(s -> s.setCoinPower(s.getCoinPower() + 1));
                gs.getProgressao().setClashNivel(gs.getProgressao().getClashNivel() + 1);
            }
        });
    }

    @FXML private void voltar() { Navegar.ir("area"); }
}
