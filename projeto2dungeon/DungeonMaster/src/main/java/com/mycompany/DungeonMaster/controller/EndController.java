package com.mycompany.DungeonMaster.controller;

import com.mycompany.DungeonMaster.dao.playerDAO;
import com.mycompany.DungeonMaster.model.GameState;
import com.mycompany.DungeonMaster.util.Navegar;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class EndController {

    @FXML private Label lblWaveFinal;
    @FXML private Label lblPontos;
    @FXML private Label lblNome;

    @FXML
    public void initialize() {
        GameState gs = GameState.getInstance();
        int wave = gs.getCiclo().getWaveAtual();
        int pontos = gs.getProgressao().getPontos();
        String nome = gs.getNomeJogador();

        if (lblNome    != null) lblNome.setText("Jogador: " + nome);
        if (lblWaveFinal != null) lblWaveFinal.setText("Wave alcançada: " + wave);
        if (lblPontos  != null) lblPontos.setText("Pontos: " + pontos);

        // Salva resultado no banco
        playerDAO.salvarResultadoRun(nome, wave);
    }

    @FXML
    private void voltarMenu() {
        Navegar.ir("menu");
    }

    @FXML
    private void irUpgrades() {
        Navegar.ir("upgrades");
    }
}
