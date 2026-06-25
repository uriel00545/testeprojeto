package com.mycompany.DungeonMaster.controller;

import com.mycompany.DungeonMaster.dao.playerDAO;
import com.mycompany.DungeonMaster.model.GameState;
import com.mycompany.DungeonMaster.model.Player;
import com.mycompany.DungeonMaster.util.Navegar;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

public class MenuController {

    @FXML 
    private TextField tfNome;
    
    private Player player;
    

    @FXML
    private void jogar() {
        String nome = tfNome != null ? tfNome.getText().trim() : "";
        if (nome.isEmpty()) nome = "Sinner";

        GameState.reset();
        GameState gs = GameState.getInstance();
        gs.setNomeJogador(nome);
        gs.setPlayer(playerDAO.buscarOuCriar(nome));
        Navegar.ir("area");
    }

    @FXML
    private void abrirRanking() {
        Navegar.ir("ranking");
    }

    @FXML
    private void abrirCreditos() {
        Navegar.ir("creditos");
    }

    @FXML
    private void fecharJogo() {
        System.exit(0);
    }

    public void setTfNome(TextField tfNome) {
        this.tfNome = tfNome;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }
    
    
}
