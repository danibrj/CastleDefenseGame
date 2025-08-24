//import javafx.geometry.Pos;
//import javafx.scene.Scene;
//import javafx.scene.control.Alert;
//import javafx.scene.control.Button;
//import javafx.scene.control.Label;
//import javafx.scene.control.Slider;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.layout.HBox;
//import javafx.scene.layout.StackPane;
//import javafx.scene.layout.VBox;
//import javafx.scene.media.Media;
//import javafx.scene.media.MediaPlayer;
//
//public class Menu {
//
//    public void mainMenu(boolean isPlaying,){
//        Label label = new Label("welcome to game");
//        label.setStyle("-fx-font-size: 40px;");
//        Button bt1 = new Button("start new game");
//        Button bt2 = new Button("select map");
//        Button bt3 = new Button("game level");
//
//        bt1.setPrefSize(200, 60);
//        bt2.setPrefSize(200, 60);
//        bt3.setPrefSize(200, 60);
//
//
//        bt1.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");
//        bt2.setStyle(("-fx-background-color: #0A7500; -fx-text-fill: white;"));
//        bt3.setStyle(("-fx-background-color: #0000FF; -fx-text-fill: white;"));
//
////        bt1.getStylesheets().add("red-button");
//
//        HBox root1 = new HBox(10);
//        root1.getChildren().addAll(bt1, bt2, bt3);
//        root1.setAlignment(Pos.CENTER);
////------------------------------------------------------------
//        Media media = new Media(getClass().getResource("/audios/war2.mp3").toExternalForm());
//
//        MediaPlayer mediaPlayer = new MediaPlayer(media);
//
//        // لود آیکون‌ها
//        Image playIcon = new Image(getClass().getResource("/images/Picsart_25-08-08_04-20-04-669.png").toExternalForm());
//        Image pauseIcon = new Image(getClass().getResource("/images/Picsart_25-08-08_04-24-20-697.png").toExternalForm());
//
//        ImageView playView = new ImageView(playIcon);
//        playView.setFitWidth(40);
//        playView.setFitHeight(40);
//
//        ImageView pauseView = new ImageView(pauseIcon);
//        pauseView.setFitWidth(40);
//        pauseView.setFitHeight(40);
//
//        // دکمه با تصویر
//        Button playPauseBtn = new Button();
//        playPauseBtn.setGraphic(playView); // پیش‌فرض روی Play
//
//        playPauseBtn.setOnAction(e -> {
//            if (isPlaying) {
//                mediaPlayer.pause();
//                playPauseBtn.setGraphic(playView); // برگرد به پلی
//            } else {
//                mediaPlayer.play();
//                playPauseBtn.setGraphic(pauseView); // بزار روی پاز
//            }
//            isPlaying = !isPlaying;
//        });
//
//        // اسلایدر صدا
//        Slider volumeSlider = new Slider(0, 1, 0.5);
//        mediaPlayer.volumeProperty().bind(volumeSlider.valueProperty());
//
//        HBox root2 = new HBox(15, playPauseBtn, volumeSlider);
//        root2.setStyle("-fx-padding: 20; -fx-alignment: center;");
//
//        VBox root3 = new VBox(80, root1, root2);
//        root3.setAlignment(Pos.TOP_CENTER);
////------------------------------------------------------------
//
//
//        StackPane buttonsPane = new StackPane(root3);
//        buttonsPane.setPrefHeight(200); // ارتفاع دلخواه که فضای کافی باشه
//        buttonsPane.setAlignment(Pos.CENTER);
//
//        VBox root4 = new VBox(80, label, buttonsPane);
//        root4.setAlignment(Pos.TOP_CENTER);
//
//        Scene scene1 = new Scene(root4, 800, 400);
//
//        scene1.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
//        scene1.getStylesheets().add("root");
////        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
//        //--------------------------------
//        bt2.setOnAction(e -> {
//            if (mapSelectionStage == null) {
//                openMapSelectionWindow();
//            } else {
//                mapSelectionStage.show();
//            }
//        });
//
//        bt1.setOnAction(e -> {
//            if (selectedMap == null) {
//                Alert alert = new Alert(Alert.AlertType.WARNING);
//                alert.setTitle("No Map Selected");
//                alert.setHeaderText(null);
//                alert.setContentText("Please select a map first.");
//                alert.showAndWait();
//                return;
//            }
//            StartGame startGame = new StartGame();
//            mediaPlayer.pause();
//            startGame.startGameWithMap(selectedMap, stage,gameLevel);
//        });
//
//        bt3.setOnAction(e ->{
//            if (gameLevelStage == null) {
//                openGameLevelWindow();
//            } else {
//                gameLevelStage.show();
//            }
//        });
//        //--------------------------------
//
//
//        stage.setTitle("game");
//        stage.setScene(scene1);
//        stage.show();
//    }
//}
