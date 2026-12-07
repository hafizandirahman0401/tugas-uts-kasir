
package com.kasir;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.web.WebView;
import javafx.scene.web.WebEngine;
import javafx.stage.Stage;

import java.io.File;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        WebView browser = new WebView();
        WebEngine engine = browser.getEngine();

        engine.setJavaScriptEnabled(true);

        File folderData = new File(
            System.getProperty("user.home"),
            ".serbamart-hafiz"
        );

        if (!folderData.exists() && !folderData.mkdirs()) {
            System.out.println(
                "Peringatan: folder penyimpanan gagal dibuat."
            );
        }

        engine.setUserDataDirectory(folderData);

        File fileWebsite = new File(
            System.getProperty("user.dir"),
            "index.html"
        );

        engine.getLoadWorker().stateProperty().addListener(
            (observable, oldState, newState) -> {
                if (newState == javafx.concurrent.Worker.State.SUCCEEDED) {
                    System.out.println(
                        "Halaman berhasil dimuat: "
                        + engine.getLocation()
                    );
                }

                if (newState == javafx.concurrent.Worker.State.FAILED) {
                    System.out.println(
                        "Gagal memuat halaman: "
                        + engine.getLocation()
                    );
                }
            }
        );

        if (fileWebsite.exists()) {
            System.out.println(
                "Membuka HTML lokal: "
                + fileWebsite.getAbsolutePath()
            );

            engine.load(fileWebsite.toURI().toString());
        } else {
            System.out.println(
                "File index.html tidak ditemukan: "
                + fileWebsite.getAbsolutePath()
            );
        }

        Scene scene = new Scene(browser, 1200, 800);

        stage.setTitle("KASIR TOKO SERBAMART HAFIZ");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
