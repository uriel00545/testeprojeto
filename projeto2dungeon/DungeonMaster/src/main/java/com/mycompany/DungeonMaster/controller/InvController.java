package com.mycompany.DungeonMaster.controller;

import com.mycompany.DungeonMaster.model.GameState;
import com.mycompany.DungeonMaster.model.Skill;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

public class InvController {

    @FXML private ListView<String> listSkills;
    @FXML private Label lblNome;
    @FXML private Label lblHp;

    @FXML
    public void initialize() {
        GameState gs = GameState.getInstance();
        if (gs.getPlayer() == null) return;

        if (lblNome != null) lblNome.setText(gs.getPlayer().getNome());
        if (lblHp   != null) lblHp.setText("HP: " + gs.getPlayer().getHp() + "/" + gs.getPlayer().getMaxHp());

        if (listSkills != null) {
            listSkills.getItems().clear();
            for (Skill s : gs.getPlayer().getSkills()) {
                listSkills.getItems().add(String.format(
                    "%s  [base:%d  moeda:%dx%d]  %s | %s",
                    s.getNome(), s.getBasePower(),
                    s.getCoinPower(), s.getCoinCount(),
                    s.getTipo(), s.getDamageType()
                ));
            }
        }
    }

    /** Fecha esta janela (Stage secundário) */
    @FXML
    private void fechar() {
        Stage stage = (Stage) listSkills.getScene().getWindow();
        stage.close();
    }
}
