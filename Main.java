import javafx.animation.PauseTransition;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.stage.Stage;


import javafx.scene.Scene;


import javafx.scene.media.Media;
import javafx.util.Duration;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.nio.file.Paths;
import java.util.Locale;

public class Main extends Application {
    public static void main(String[] args) {
        Locale.setDefault(Locale.ENGLISH);
        launch(args);
    }

    private String[][] selectedMap;
    private Stage mapSelectionStage = null;
    private Stage gameLevelStage = null;
    private boolean isPlaying = false;
    private String gameLevel;
    private GameManager gameManager;

    public GameManager getGameManager() {
        return gameManager;
    }

    @Override
    public void start(Stage stage) {
        stage.setResizable(false);
//        audioManager = new AudioManager();
        this.gameManager = new GameManager();

        String[][] map = {
                {"images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile030", "images/towerDefense_tile023", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157"},
                {"images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile030", "images/towerDefense_tile023", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157"},
                {"images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile030", "images/towerDefense_tile046", "images/towerDefense_tile047", "images/towerDefense_tile047", "images/towerDefense_tile185", "images/towerDefense_tile142", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157"},
                {"images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile030", "images/towerDefense_tile005", "images/towerDefense_tile006", "images/towerDefense_tile006", "images/towerDefense_tile145", "images/towerDefense_tile166", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile111", "images/towerDefense_tile157"},
                {"images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile030", "images/towerDefense_tile028", "images/towerDefense_tile029", "images/towerDefense_tile107", "images/towerDefense_tile168", "images/towerDefense_tile189", "images/towerDefense_tile190", "images/towerDefense_tile190", "images/towerDefense_tile190", "images/towerDefense_tile185", "images/towerDefense_tile185", "images/towerDefense_tile185", "images/towerDefense_tile185", "images/towerDefense_tile185", "images/towerDefense_tile185", "images/towerDefense_tile185", "images/towerDefense_tile185", "images/towerDefense_tile254", "images/towerDefense_tile254", "images/towerDefense_tile254", "images/towerDefense_tile254", "images/towerDefense_tile211", "images/towerDefense_tile157", "images/towerDefense_tile088", "images/towerDefense_tile157"},
                {"images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile030", "images/towerDefense_tile028", "images/towerDefense_tile029", "images/towerDefense_tile107", "images/towerDefense_tile168", "images/towerDefense_tile143", "images/towerDefense_tile144", "images/towerDefense_tile144", "images/towerDefense_tile144", "images/towerDefense_tile139", "images/towerDefense_tile139", "images/towerDefense_tile139", "images/towerDefense_tile139", "images/towerDefense_tile139", "images/towerDefense_tile139", "images/towerDefense_tile139", "images/towerDefense_tile139", "images/towerDefense_tile208", "images/towerDefense_tile208", "images/towerDefense_tile208", "images/towerDefense_tile209", "images/towerDefense_tile230", "images/towerDefense_tile157", "images/towerDefense_tile111", "images/towerDefense_tile157"},
                {"images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile030", "images/towerDefense_tile051", "images/towerDefense_tile052", "images/towerDefense_tile052", "images/towerDefense_tile191", "images/towerDefense_tile166", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile232", "images/towerDefense_tile230", "images/towerDefense_tile157", "images/towerDefense_tile088", "images/towerDefense_tile157"},
//                {"images/towerDefense_tile158","images/towerDefense_tile158","images/towerDefense_tile158","images/towerDefense_tile032"},
                {"images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile031", "images/towerDefense_tile006", "images/towerDefense_tile006", "images/towerDefense_tile006", "images/towerDefense_tile144", "images/towerDefense_tile170", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile232", "images/towerDefense_tile230", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157"},
                {"images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile232", "images/towerDefense_tile253", "images/towerDefense_tile254", "images/towerDefense_tile254", "images/towerDefense_tile254"},
                {"images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile088", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile232", "images/towerDefense_tile207", "images/towerDefense_tile208", "images/towerDefense_tile208", "images/towerDefense_tile208"},
                {"images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile232", "images/towerDefense_tile230", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157"},
                {"images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile008", "images/towerDefense_tile052", "images/towerDefense_tile052", "images/towerDefense_tile052", "images/towerDefense_tile190", "images/towerDefense_tile147", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile232", "images/towerDefense_tile230", "images/towerDefense_tile157", "images/towerDefense_tile088", "images/towerDefense_tile157"},
//                {"images/towerDefense_tile158","images/towerDefense_tile158","images/towerDefense_tile158","images/towerDefense_tile029","images/towerDefense_tile029"},
                {"images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile030", "images/towerDefense_tile005", "images/towerDefense_tile006", "images/towerDefense_tile006", "images/towerDefense_tile145", "images/towerDefense_tile166", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile232", "images/towerDefense_tile230", "images/towerDefense_tile157", "images/towerDefense_tile111", "images/towerDefense_tile157"},
                {"images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile030", "images/towerDefense_tile028", "images/towerDefense_tile029", "images/towerDefense_tile107", "images/towerDefense_tile168", "images/towerDefense_tile189", "images/towerDefense_tile190", "images/towerDefense_tile190", "images/towerDefense_tile190", "images/towerDefense_tile185", "images/towerDefense_tile185", "images/towerDefense_tile185", "images/towerDefense_tile185", "images/towerDefense_tile185", "images/towerDefense_tile185", "images/towerDefense_tile185", "images/towerDefense_tile185", "images/towerDefense_tile254", "images/towerDefense_tile254", "images/towerDefense_tile254", "images/towerDefense_tile255", "images/towerDefense_tile230", "images/towerDefense_tile157", "images/towerDefense_tile088", "images/towerDefense_tile157"},
                {"images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile030", "images/towerDefense_tile028", "images/towerDefense_tile029", "images/towerDefense_tile107", "images/towerDefense_tile168", "images/towerDefense_tile143", "images/towerDefense_tile144", "images/towerDefense_tile144", "images/towerDefense_tile144", "images/towerDefense_tile139", "images/towerDefense_tile139", "images/towerDefense_tile139", "images/towerDefense_tile139", "images/towerDefense_tile139", "images/towerDefense_tile139", "images/towerDefense_tile139", "images/towerDefense_tile139", "images/towerDefense_tile208", "images/towerDefense_tile208", "images/towerDefense_tile208", "images/towerDefense_tile208", "images/towerDefense_tile234", "images/towerDefense_tile157", "images/towerDefense_tile111", "images/towerDefense_tile157"},
                {"images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile030", "images/towerDefense_tile051", "images/towerDefense_tile052", "images/towerDefense_tile052", "images/towerDefense_tile191", "images/towerDefense_tile166", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile093", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157"},
                {"images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile030", "images/towerDefense_tile299", "images/towerDefense_tile001", "images/towerDefense_tile001", "images/towerDefense_tile139", "images/towerDefense_tile165", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157"},
                {"images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile030", "images/towerDefense_tile023", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157"},
                {"images/towerDefense_tile029", "images/towerDefense_tile029", "images/towerDefense_tile030", "images/towerDefense_tile023", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157", "images/towerDefense_tile157"},

                
        };

        SaveMaps saveMaps = new SaveMaps();

        try {
            saveMaps.saveMap(map, "maps/map_data.ser");
        } catch (IOException e) {
            e.printStackTrace();
        }


//        ImageView imgv = new ImageView(new Image("images/towerDefense_tile039.png"));
////        imgv.setFitWidth(50);
//        imgv.setPreserveRatio(true);


//        VBox vb = new VBox(grid,imgv);


        menu(stage);


    }

    public void menu(Stage stage){
        Media welcome = new Media(Paths.get("audios/Audio_250993.mp3").toUri().toString());
        MediaPlayer welcomePlay = AudioManager.getInstance().register(new MediaPlayer(welcome));

        PauseTransition delay = new PauseTransition(Duration.seconds(1));
        delay.setOnFinished(e -> welcomePlay.play());
        gameManager.register(delay);
        delay.play();

        Label label = new Label("welcome to game");
        label.setStyle("-fx-font-size: 40px;");
        Button bt1 = new Button("start new game");
        Button bt2 = new Button("select map");
        Button bt3 = new Button("game level");

        bt1.setPrefSize(200, 60);
        bt2.setPrefSize(200, 60);
        bt3.setPrefSize(200, 60);


        bt1.setStyle("-fx-background-color: #2E2E2E; -fx-text-fill: white;");
        bt2.setStyle(("-fx-background-color: #2E2E2E; -fx-text-fill: white;"));
        bt3.setStyle(("-fx-background-color: #2E2E2E; -fx-text-fill: white;"));

//        bt1.getStylesheets().add("red-button");

        HBox root1 = new HBox(10);
        root1.getChildren().addAll(bt1, bt2, bt3);
        root1.setAlignment(Pos.CENTER);
//------------------------------------------------------------
        Media media = new Media(getClass().getResource("/audios/war2.mp3").toExternalForm());

        MediaPlayer mediaPlayer = AudioManager.getInstance().register(new MediaPlayer(media));

        // لود آیکون‌ها
        Image playIcon = new Image(getClass().getResource("/images/Picsart_25-08-08_04-20-04-669.png").toExternalForm());
        Image pauseIcon = new Image(getClass().getResource("/images/Picsart_25-08-08_04-24-20-697.png").toExternalForm());

        ImageView playView = new ImageView(playIcon);
        playView.setFitWidth(40);
        playView.setFitHeight(40);

        ImageView pauseView = new ImageView(pauseIcon);
        pauseView.setFitWidth(40);
        pauseView.setFitHeight(40);

        // دکمه با تصویر
        Button playPauseBtn = new Button();
        playPauseBtn.setGraphic(playView); // پیش‌فرض روی Play

        playPauseBtn.setOnAction(e -> {
            if (isPlaying) {
                mediaPlayer.pause();
                playPauseBtn.setGraphic(playView); // برگرد به پلی
            } else {
                mediaPlayer.play();
                playPauseBtn.setGraphic(pauseView); // بزار روی پاز
            }
            isPlaying = !isPlaying;
        });

        // اسلایدر صدا
        Slider volumeSlider = new Slider(0, 1, 0.5);
        mediaPlayer.volumeProperty().bind(volumeSlider.valueProperty());
        volumeSlider.setStyle("-fx-background-color: #2E2E2E; -fx-color: #2E2E2E;");
        HBox root2 = new HBox(15, playPauseBtn, volumeSlider);
        root2.setStyle("-fx-padding: 20; -fx-alignment: center;");

        VBox root3 = new VBox(80, root1, root2);
        root3.setAlignment(Pos.TOP_CENTER);
//------------------------------------------------------------


        StackPane buttonsPane = new StackPane(root3);
        buttonsPane.setPrefHeight(200); // ارتفاع دلخواه که فضای کافی باشه
        buttonsPane.setAlignment(Pos.CENTER);

        VBox root4 = new VBox(80, label, buttonsPane);
        root4.setAlignment(Pos.TOP_CENTER);

        Scene scene1 = new Scene(root4, 800, 400);

        scene1.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        scene1.getStylesheets().add("root");
//        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        Media s1 = new Media(getClass().getResource("/audios/choose-level.mp3").toExternalForm());
        MediaPlayer sp1 = AudioManager.getInstance().register(new MediaPlayer(s1));
        sp1.setVolume(2);
        Media s2 = new Media(getClass().getResource("/audios/choose-map.mp3").toExternalForm());
        MediaPlayer sp2 = AudioManager.getInstance().register(new MediaPlayer(s2));
        sp2.setVolume(2);

        //--------------------------------
        bt2.setOnAction(e -> {
            sp2.stop();
            sp2.seek(Duration.ZERO);
            sp2.play();
            if (mapSelectionStage == null) {
                openMapSelectionWindow();
            } else {
                mapSelectionStage.show();
            }
        });

        bt1.setOnAction(e -> {
            if (selectedMap == null) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("No Map Selected");
                alert.setHeaderText(null);
                alert.setContentText("Please select a map first.");
                alert.showAndWait();
                return;
            }
            welcomePlay.pause();
            StartGame startGame = new StartGame(this);
            mediaPlayer.pause();
            startGame.startGameWithMap(selectedMap, stage,gameLevel);
        });

        bt3.setOnAction(e ->{
            sp1.stop();
            sp1.seek(Duration.ZERO);
            sp1.play();
            if (gameLevelStage == null) {
                openGameLevelWindow();
            } else {
                gameLevelStage.show();
            }
        });
        //--------------------------------


        stage.setTitle("game");
        stage.setScene(scene1);
        stage.show();

    }

    public void openGameLevelWindow(){
        gameLevelStage = new Stage();
        HBox levelBox = new HBox(20);
        levelBox.setAlignment((Pos.CENTER));
//        levelBox.setStyle("-fx-padding: 20;-fx-width:800px;-fx-height:400px; -fx-background-image: images/back.png");

        Button easyLevel = new Button("Easy");
        Button interLevel = new Button("Intermediate");
        Button hardLevel = new Button("Hard");

        easyLevel.setPrefSize(200, 60);
        interLevel.setPrefSize(200, 60);
        hardLevel.setPrefSize(200, 60);


        easyLevel.setStyle("-fx-background-color: #2E2E2E; -fx-text-fill: white;");
        interLevel.setStyle(("-fx-background-color: #2E2E2E; -fx-text-fill: white;"));
        hardLevel.setStyle(("-fx-background-color: #2E2E2E; -fx-text-fill: white;"));

        easyLevel.setOnAction(e -> {
            gameLevel = easyLevel.getText();
            System.out.println("user select easy level");
        });
        interLevel.setOnAction(e -> {
            gameLevel = interLevel.getText();
            System.out.println("user select intermediate level");
        });
        hardLevel.setOnAction(e -> {
            gameLevel = hardLevel.getText();
            System.out.println("user select hard level");
        });


        levelBox.getChildren().addAll(easyLevel,interLevel,hardLevel);


        levelBox.getStyleClass().add("root3");

        Scene scene = new Scene(levelBox,800,400);

        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());


        levelBox.setStyle("-fx-background-color: #00402C;");

        gameLevelStage.setTitle("Select level");
        gameLevelStage.setScene(scene);
        gameLevelStage.show();

    }



    private void openMapSelectionWindow() {
        mapSelectionStage = new Stage();
        HBox imagesBox = new HBox(20);
        imagesBox.setAlignment(Pos.CENTER);
        imagesBox.setStyle("-fx-padding: 20;");

        ImageView map1Image = new ImageView(new Image("images/Screenshot 2025-09-02 021125.png"));
        map1Image.setFitWidth(120);
        map1Image.setPreserveRatio(true);
        map1Image.setStyle("-fx-cursor: hand;");
        map1Image.setOnMouseClicked(e -> {
            selectedMap = loadMapFromFile("maps/map_data.ser");
            System.out.println("Map 1 selected!");
        });

        Label map1Name = new Label("first map");
        map1Name.setTextFill(Color.WHITE);
        VBox map1Box = new VBox(5, map1Image, map1Name);
        map1Box.setAlignment(Pos.CENTER);

        imagesBox.getChildren().addAll(map1Box);
        imagesBox.getStyleClass().add("root4");

        Scene scene = new Scene(imagesBox, 800, 400);

        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());


        imagesBox.setStyle("-fx-background-color: #00402C;");
        mapSelectionStage.setTitle("Select a Map");
        mapSelectionStage.setScene(scene);
        mapSelectionStage.show();
    }

    private String[][] loadMapFromFile(String path) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
            return (String[][]) ois.readObject();
        } catch (IOException | ClassNotFoundException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public void restart(Stage stage) {
        try {
            start(stage); // برنامه دوباره از اول شروع میشه
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
//import javafx.application.Application;
//import javafx.application.Application;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.layout.GridPane;
//import javafx.stage.Stage;
//import javafx.scene.control.Label;
//import javafx.scene.control.Button;
//import javafx.scene.control.TextField;
//import javafx.scene.layout.VBox;
//import javafx.scene.Scene;


//public class Main extends Application {
//    public static void main(String[] args){
//        launch(args);
//    }
//    @Override
//    public void start(Stage daniel){
//        String[][] map ={
//                {"towerDefense_tile029"},
//                {"towerDefense_tile144"},
//                {"towerDefense_tile158"},
//                {"towerDefense_tile190"},
//                {"towerDefense_tile029"},
//                {"towerDefense_tile029"},
//                {"towerDefense_tile144"},
//                {"towerDefense_tile158"},
//                {"towerDefense_tile190"},
//                {"towerDefense_tile029"},
//
//        };
//
//        GridPane grid = new GridPane();
//        for(int row =0 ; row < map.length ; row++){
//            for(int col=0; col<map[0].length;col++){
//                String type = map[row][col];
//                Image img = new Image(type+".png");
//                ImageView imgv = new ImageView(img);
//                imgv.setFitWidth(50);
//                imgv.setFitHeight(50);
//
//                grid.add(imgv,col,row);
//            }
//        }
//
//
/// /        for (int row = 0; row < map.length; row++) {
/// /            for (int col = 0; col < map[0].length; col++) {
/// /                String type = map[row][col];
/// /                Image img = new Image("file:assets/" + type + ".png");
/// /                ImageView imageView = new ImageView(img);
/// /                imageView.setFitWidth(64); // اندازه هر تایل
/// /                imageView.setFitHeight(64);
/// /
/// /                grid.add(imageView, col, row);
/// /            }
/// /        }
//
//
//
//
//
//
//
//
//
//
//
//        Label label=new Label("Enter your name");
//        TextField textField =new TextField();
//        Button button=new Button("Daniel");
//        Label label1=new Label();
//        button.setOnAction(e->{
//            String daniel1=textField.getText();
//            label1.setText("Hello "+daniel1);
//
//        });
//        VBox aten=new VBox(10);
//        aten.getChildren().addAll(label,textField,button,label1);
//        Scene atscence=new Scene(aten,300,200);
//        daniel.setTitle("FT");
//        daniel.setScene(atscence);
//        daniel.show();
//
//    }
//}
