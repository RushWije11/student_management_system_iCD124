package com.icet.project;

import controllers.TitleBar;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.text.Font;

public class Starter extends Application {
    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
        Parent content = FXMLLoader.load(getClass().getResource("/View/login_page.fxml"));
        TitleBar.show(stage, content);
    }

    }

