package cl.duoc.vinilostore;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application{
    @Override
    public void start(Stage stage) throws Exception {

        System.out.println("Clase: " + App.class.getName());

        System.out.println("Classpath:");
        System.out.println(System.getProperty("java.class.path"));

        System.out.println("Recurso relativo:");
        System.out.println(App.class.getResource("view/main-view.fxml"));

        System.out.println("Recurso absoluto:");
        System.out.println(App.class.getResource(
                "/cl/duoc/vinilostore/view/main-view.fxml"
        ));

        FXMLLoader loader = new FXMLLoader(App.class.getResource("view/main-view.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setTitle("Tienda de vinilos y CD — Vinilo Store");
        stage.setScene(scene);
        stage.show();
    }
}

