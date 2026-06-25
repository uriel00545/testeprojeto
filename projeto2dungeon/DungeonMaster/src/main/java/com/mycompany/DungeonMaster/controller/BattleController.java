package com.mycompany.DungeonMaster.controller;

import com.mycompany.DungeonMaster.model.*;
import com.mycompany.DungeonMaster.util.Navegar;
import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;

public class BattleController {

    @FXML private Label LWave;
    @FXML private Label LPlayerName;
    @FXML private Label LPlayerHp;
    @FXML private ProgressBar PbPlayerHp;

    @FXML private Label LEnemyName;
    @FXML private Label LEnemyHp;
    @FXML private ProgressBar PbEnemyHp;

    @FXML private HBox HBSkills;
    @FXML private TextArea TALog;
    @FXML private Label LTurno;
    @FXML private Label LStatus;
    @FXML private Label LPontos;

    private final GameState gs = GameState.getInstance();

    private Player player;
    private Inimigo inimigoAtual;

    private int turno = 1;
    private boolean aguardandoInput = true;

    @FXML
    public void initialize() {
        if (gs.getPlayer() == null) {
            gs.setPlayer(PlayerFactory.criarPadrao());
        }

        player = gs.getPlayer();

        gs.iniciarWave();

        if (gs.getInimigosAtuais().isEmpty()) {
            throw new IllegalStateException("Nenhum inimigo na wave!");
        }

        inimigoAtual = gs.getInimigosAtuais().get(0);

        construirBotoesSkills();
        atualizarUI();

        log("=== Wave " + gs.getCiclo().getWaveAtual() + " iniciada! ===");

        if (gs.getCiclo().isBossWave()) {
            log("⚠ BOSS WAVE!");
        }

        setStatus("Escolha sua skill para atacar.");
    }

    private void construirBotoesSkills() {
        HBSkills.getChildren().clear();

        for (Skill skill : player.getSkills()) {
            Button btn = new Button(formatarSkill(skill));

            btn.setPrefWidth(130);
            btn.setPrefHeight(70);
            btn.setWrapText(true);

            btn.setFont(Font.font("System", FontWeight.BOLD, 11));

            estilizarBotaoSkill(btn, skill);

            btn.setOnAction(e -> {
                if (aguardandoInput && skill != null) {
                    executarTurno(skill);
                }
            });

            HBSkills.getChildren().add(btn);
        }
    }

    private String formatarSkill(Skill s) {
        return String.format(
                "%s\n[%d + %dx%d]\n%s | %s",
                s.getNome(),
                s.getBasePower(),
                s.getCoinPower(),
                s.getCoinCount(),
                s.getTipo(),
                s.getDamageType()
        );
    }

    private void estilizarBotaoSkill(Button btn, Skill skill) {

        String cor = switch (skill.getTipo()) {
            case ATTACK -> "#8B1A1A";
            case DEFENSE -> "#1A3A8B";
            case EVADE -> "#1A6B2A";
        };

        btn.setStyle(
                "-fx-background-color: " + cor + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-border-color: #FFD700;" +
                        "-fx-border-width: 1.5;" +
                        "-fx-border-radius: 4;" +
                        "-fx-background-radius: 4;"
        );
    }

    private void executarTurno(Skill skillPlayer) {

        if (skillPlayer == null || inimigoAtual == null) return;

        aguardandoInput = false;
        HBSkills.setDisable(true);

        log("\n─── Turno " + turno + " ───");

        Skill skillInimigo = inimigoAtual.getAi()
                .chooseAction(inimigoAtual, null, null)
                .getSkill();

        log(player.getNome() + " usa: " + skillPlayer.getNome());
        log(inimigoAtual.getNome() + " usa: " + skillInimigo.getNome());

        Clash clash = new Clash(skillPlayer, skillInimigo);
        String resultado = clash.aplicar(player, inimigoAtual);

        log(resultado);

        atualizarUI();

        turno++;

        PauseTransition pausa = new PauseTransition(Duration.millis(600));
        pausa.setOnFinished(e -> verificarEstado());
        pausa.play();
    }

    private void verificarEstado() {

        if (!player.Tavivo()) {
            log("\n💀 Jogador derrotado!");
            finalizarBatalha(false);
            return;
        }

        if (!inimigoAtual.Tavivo()) {

            log("\n✅ Inimigo derrotado!");

            List<Inimigo> vivos = new ArrayList<>(
                    gs.getInimigosAtuais()
            );

            vivos.removeIf(i -> !i.Tavivo());

            if (vivos.isEmpty()) {
                log("=== Wave concluída! ===");
                finalizarBatalha(true);
                return;
            }

            inimigoAtual = vivos.get(0);
            log("Novo inimigo: " + inimigoAtual.getNome());
        }

        habilitarInput();
    }

    private void finalizarBatalha(boolean vitoria) {

        HBSkills.setDisable(true);

        PauseTransition pausa = new PauseTransition(Duration.seconds(1.5));

        pausa.setOnFinished(e -> {

            if (vitoria) {
                gs.avancarWave();

                if (gs.getCiclo().getWaveAtual() > 10) {
                    Navegar.ir("bossfinal");
                } else {
                    Navegar.ir("area");
                }

            } else {
                Navegar.ir("end");
            }
        });

        pausa.play();
    }

    private void atualizarUI() {

        int wave = gs.getCiclo().getWaveAtual();
        boolean boss = gs.getCiclo().isBossWave();

        LWave.setText("Wave " + wave + (boss ? " ⚠ BOSS" : ""));

        LPlayerName.setText(player.getNome());
        LPlayerHp.setText(player.getHp() + " / " + player.getMaxHp());
        PbPlayerHp.setProgress((double) player.getHp() / player.getMaxHp());

        LEnemyName.setText(inimigoAtual.getNome());
        LEnemyHp.setText(inimigoAtual.getHp() + " / " + inimigoAtual.getMaxHp());
        PbEnemyHp.setProgress((double) inimigoAtual.getHp() / inimigoAtual.getMaxHp());

        LTurno.setText("Turno: " + turno);

        if (LPontos != null && gs.getProgressao() != null) {
            LPontos.setText("Pontos: " + gs.getProgressao().getPontos());
        }
    }

    private void colorirBarra(ProgressBar pb, double ratio) {
        String cor = ratio > 0.6 ? "#44BB44" : ratio > 0.3 ? "#EE9900" : "#CC2222";
        pb.setStyle("-fx-accent: " + cor + ";");
    }

    private void log(String msg) {
        TALog.appendText(msg + "\n");
        gs.addLog(msg);
    }

    private void setStatus(String msg) {
        LStatus.setText(msg);
    }

    private void habilitarInput() {
        aguardandoInput = true;
        HBSkills.setDisable(false);
        setStatus("Escolha sua skill.");
    }
}