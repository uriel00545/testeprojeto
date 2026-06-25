package com.mycompany.DungeonMaster.controller;

import com.mycompany.DungeonMaster.dao.playerDAO;
import com.mycompany.DungeonMaster.util.Navegar;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.List;

public class RankingController {

    @FXML private TableView<RankEntry> tabelaRanking;
    @FXML private TableColumn<RankEntry, String>  colNome;
    @FXML private TableColumn<RankEntry, Integer> colWave;
    @FXML private TableColumn<RankEntry, Integer> colRuns;

    @FXML
    public void initialize() {
        if (colNome != null) colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        if (colWave != null) colWave.setCellValueFactory(new PropertyValueFactory<>("wave"));
        if (colRuns != null) colRuns.setCellValueFactory(new PropertyValueFactory<>("runs"));

        List<String[]> dados = playerDAO.ranking();
        ObservableList<RankEntry> lista = FXCollections.observableArrayList();
        for (int i = 0; i < dados.size(); i++) {
            String[] row = dados.get(i);
            lista.add(new RankEntry(i + 1, row[0], Integer.parseInt(row[1]), Integer.parseInt(row[2])));
        }
        if (tabelaRanking != null) tabelaRanking.setItems(lista);
    }

    @FXML private void voltar() { Navegar.ir("menu"); }

    /** JavaFX TableView requer propriedades públicas ou getters. */
    public static class RankEntry {
        private final int posicao;
        private final String nome;
        private final int wave;
        private final int runs;

        public RankEntry(int posicao, String nome, int wave, int runs) {
            this.posicao = posicao; this.nome = nome; this.wave = wave; this.runs = runs;
        }
        public int    getPosicao() { return posicao; }
        public String getNome()    { return nome; }
        public int    getWave()    { return wave; }
        public int    getRuns()    { return runs; }
    }
}
