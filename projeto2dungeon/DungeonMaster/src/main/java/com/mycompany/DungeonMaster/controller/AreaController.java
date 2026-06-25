package com.mycompany.DungeonMaster.controller;

import com.mycompany.DungeonMaster.model.GameState;
import com.mycompany.DungeonMaster.util.Cena;
import com.mycompany.DungeonMaster.util.Navegar;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class AreaController {

    @FXML 
    private AnchorPane AreaCena;
    @FXML
    private Label lblWaveInfo;
    @FXML 
    private Label lblPontos;

    @FXML
    public void initialize() {
        Cena.setRootContainer(AreaCena);
        Cena.mostrar("/com/mycompany/DungeonMaster/fogueira.fxml");
        atualizarInfo();
    }

    private void atualizarInfo() {
        GameState gs = GameState.getInstance();
        int wave   = gs.getCiclo().getWaveAtual();
        boolean boss = gs.getCiclo().isBossWave();
        if (lblWaveInfo != null)
            lblWaveInfo.setText("Próxima: Wave " + wave + (boss ? " ⚠ BOSS!" : ""));
        if (lblPontos != null)
            lblPontos.setText("Pontos: " + gs.getProgressao().getPontos());
    }

    @FXML private void tfogueira() { Cena.mostrar("/com/mycompany/DungeonMaster/fogueira.fxml"); }
    @FXML private void tLoja()     { Cena.mostrar("/com/mycompany/DungeonMaster/shop.fxml"); }

    
    @FXML
    private void tinv() {
        try {
            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/mycompany/DungeonMaster/inv.fxml"));
            Parent root = loader.load();
            Stage invStage = new Stage();
            invStage.setTitle("Inventário");
            invStage.setScene(new Scene(root, 480, 400));
            invStage.initOwner(AreaCena.getScene().getWindow());
            invStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void irParaBatalha() {
        Navegar.ir("battle");
    }
}
