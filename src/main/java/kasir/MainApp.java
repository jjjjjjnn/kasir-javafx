package kasir;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Entry point aplikasi kasir.
 * Kerangka awal dari Anggota 1 (View); Anggota 3 boleh mengembangkan lebih lanjut.
 */
public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/kasir/view/kasir.fxml"));
        Parent root = loader.load();

        stage.setTitle("Aplikasi Kasir - Pemesanan Makanan");
        stage.setScene(new Scene(root));
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
