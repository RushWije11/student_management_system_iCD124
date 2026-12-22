package controllers;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class TitleBar {

    public static void show(Stage stage, Parent content) {
        Image icon = new Image(TitleBar.class.getResourceAsStream("/images/logo.jpg"));
        stage.getIcons().add(icon);              // taskbar icon eka
        stage.initStyle(StageStyle.UNDECORATED); // Windows title bar eka ain karanawa


        ImageView iconView = new ImageView(icon);
        iconView.setFitWidth(20);
        iconView.setFitHeight(20);

        Region space = new Region();
        HBox.setHgrow(space, Priority.ALWAYS);


        String closeNormal = "-fx-background-color: transparent; -fx-text-fill: white; -fx-cursor: hand;";
        String closeHover  = "-fx-background-color: #E81123; -fx-text-fill: white; -fx-cursor: hand;";

        Button close = new Button("✕");
        close.setFocusTraversable(false);
        close.setStyle(closeNormal);
        close.setOnMouseEntered(e -> close.setStyle(closeHover));
        close.setOnMouseExited(e -> close.setStyle(closeNormal));
        close.setOnAction(e -> stage.close());

        String minHover  = "-fx-background-color: Green; -fx-text-fill: white; -fx-cursor: hand;";
        String minNormal = "-fx-background-color: transparent; -fx-text-fill: white; -fx-cursor: hand;";
        Button min = new Button("—");

        min.setFocusTraversable(false);
        min.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-cursor: hand;");
        min.setOnAction(e -> stage.setIconified(true));

        HBox bar = new HBox(iconView, space, min,close);
        min.setOnMouseEntered(mouseEvent -> min.setStyle(minHover));
        min.setOnMouseExited(mouseEvent -> min.setStyle(minNormal));
        bar.setAlignment(Pos.CENTER_LEFT);
        bar.setPadding(new Insets(0, 8, 0, 8));
        bar.setMinHeight(32);
        bar.setPrefHeight(32);
        bar.setStyle("-fx-background-color: #3A2A7D;");


        double[] pos = new double[2];
        bar.setOnMousePressed(e -> {
            pos[0] = e.getSceneX();
            pos[1] = e.getSceneY();
        });
        bar.setOnMouseDragged(e -> {
            stage.setX(e.getScreenX() - pos[0]);
            stage.setY(e.getScreenY() - pos[1]);
        });

        VBox root = new VBox(bar, content);
        VBox.setVgrow(content, Priority.ALWAYS);
        stage.setScene(new Scene(root));
        stage.setResizable(false);
        stage.show();
        stage.centerOnScreen();
    }


}
