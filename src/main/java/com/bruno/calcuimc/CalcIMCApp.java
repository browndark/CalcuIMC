package com.bruno.calcuimc;

import com.bruno.calcuimc.model.Pessoa;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class CalcIMCApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Título
        Label lblTitulo = new Label("Calculadora de IMC");
        lblTitulo.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        // Campos de entrada com estilo
        VBox campoNome = criarCampoInput("Nome", "Digite seu nome");
        TextField txtNome = (TextField) campoNome.getChildren().get(1);

        VBox campoPeso = criarCampoInput("Peso (kg)", "Ex: 70.5");
        TextField txtPeso = (TextField) campoPeso.getChildren().get(1);

        VBox campoAltura = criarCampoInput("Altura (m)", "Ex: 1.75");
        TextField txtAltura = (TextField) campoAltura.getChildren().get(1);

        // Botão estilizado
        Button btnCalcular = new Button("CALCULAR IMC");
        btnCalcular.setPrefWidth(250);
        btnCalcular.setPrefHeight(45);
        btnCalcular.setStyle(
                "-fx-background-color: #3498db;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 10;" +
                        "-fx-cursor: hand;"
        );

        // Efeito hover no botão
        btnCalcular.setOnMouseEntered(e ->
                btnCalcular.setStyle(
                        "-fx-background-color: #2980b9;" +
                                "-fx-text-fill: white;" +
                                "-fx-font-size: 16px;" +
                                "-fx-font-weight: bold;" +
                                "-fx-background-radius: 10;" +
                                "-fx-cursor: hand;"
                )
        );
        btnCalcular.setOnMouseExited(e ->
                btnCalcular.setStyle(
                        "-fx-background-color: #3498db;" +
                                "-fx-text-fill: white;" +
                                "-fx-font-size: 16px;" +
                                "-fx-font-weight: bold;" +
                                "-fx-background-radius: 10;" +
                                "-fx-cursor: hand;"
                )
        );

        // Área de resultado
        VBox boxResultado = new VBox(10);
        boxResultado.setAlignment(Pos.CENTER);
        boxResultado.setPadding(new Insets(20));
        boxResultado.setStyle(
                "-fx-background-color: #ecf0f1;" +
                        "-fx-background-radius: 10;" +
                        "-fx-border-color: #bdc3c7;" +
                        "-fx-border-radius: 10;" +
                        "-fx-border-width: 2;"
        );
        boxResultado.setVisible(false);

        Label lblIMC = new Label();
        lblIMC.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Label lblClassificacao = new Label();
        lblClassificacao.setStyle("-fx-font-size: 16px;");

        boxResultado.getChildren().addAll(lblIMC, lblClassificacao);

        // Ação do botão
        btnCalcular.setOnAction(e -> {
            try {
                String nome = txtNome.getText().trim();
                double peso = Double.parseDouble(txtPeso.getText().replace(",", "."));
                double altura = Double.parseDouble(txtAltura.getText().replace(",", "."));

                if (peso <= 0 || altura <= 0) {
                    mostrarErro(lblIMC, lblClassificacao, boxResultado);
                    return;
                }

                Pessoa pessoa = new Pessoa(nome, peso, altura);
                double imc = pessoa.calcularIMC();
                String classificacao = classificarIMC(imc);
                String corIMC = getCorIMC(imc);

                lblIMC.setText(String.format("IMC: %.2f", imc));
                lblIMC.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: " + corIMC + ";");
                lblClassificacao.setText(classificacao);
                lblClassificacao.setStyle("-fx-font-size: 16px; -fx-text-fill: #2c3e50;");

                boxResultado.setVisible(true);
            } catch (NumberFormatException ex) {
                mostrarErro(lblIMC, lblClassificacao, boxResultado);
            }
        });

        // Layout principal
        VBox root = new VBox(20);
        root.setPadding(new Insets(40));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #ffffff, #f8f9fa);");

        root.getChildren().addAll(
                lblTitulo,
                campoNome,
                campoPeso,
                campoAltura,
                btnCalcular,
                boxResultado
        );

        Scene scene = new Scene(root, 500, 650);
        primaryStage.setTitle("Calculadora de IMC");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }


    private VBox criarCampoInput(String label, String placeholder) {
        VBox box = new VBox(8);
        Label lbl = new Label(label);
        lbl.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #34495e;");

        TextField txt = new TextField();
        txt.setPromptText(placeholder);
        txt.setPrefHeight(40);
        txt.setStyle(
                "-fx-font-size: 14px;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-radius: 8;" +
                        "-fx-border-color: #bdc3c7;" +
                        "-fx-border-width: 2;" +
                        "-fx-padding: 10;"
        );

        box.getChildren().addAll(lbl, txt);
        return box;
    }

    private void mostrarErro(Label lblIMC, Label lblClassificacao, VBox boxResultado) {
        lblIMC.setText("ERRO!");
        lblIMC.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #e74c3c;");
        lblClassificacao.setText("Digite valores válidos");
        lblClassificacao.setStyle("-fx-font-size: 16px; -fx-text-fill: #c0392b;");
        boxResultado.setVisible(true);
    }

    private String getCorIMC(double imc) {
        if (imc < 18.5) return "#3498db";
        if (imc < 25) return "#27ae60";
        if (imc < 30) return "#f39c12";
        if (imc < 35) return "#e67e22";
        return "#e74c3c";
    }

    private String classificarIMC(double imc) {
        if (imc < 18.5) return "📊 Abaixo do peso";
        if (imc < 25) return "✅ Peso normal";
        if (imc < 30) return "⚠️ Sobrepeso";
        if (imc < 35) return "🔴 Obesidade grau I";
        if (imc < 40) return "🔴 Obesidade grau II";
        return "🔴 Obesidade grau III";
    }

    public static void main(String[] args) {
        launch(args);
    }
}PS C:\Users\Public\Workspace\CalcuIMC> git add .gitignore
PS C:\Users\Public\Workspace\CalcuIMC> git commit -m "Add gitignore"
On branch main
nothing to commit, working tree clean
PS C:\Users\Public\Workspace\CalcuIMC> git push
fatal: The current branch main has no upstream branch.
To push the current branch and set the remote as upstream, use

git push --set-upstream origin main

To have this happen automatically for branches without a tracking
upstream, see 'push.autoSetupRemote' in 'git help config'.


