import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;
import java.io.File;

public class VideoPlayer extends Application {

    @Override
    public void start(Stage stage) {

        File file = new File("lib/office.mp4"); // your video path
        Media media = new Media(file.toURI().toString());

        MediaPlayer player = new MediaPlayer(media);
        MediaView view = new MediaView(player);

        StackPane root = new StackPane(view);
        Scene scene = new Scene(root, 800, 600);

        stage.setTitle("Office Entry");
        stage.setScene(scene);
        stage.show();

        player.play();
    }

    public static void playVideo() {
        launch();
    }
}