//import javafx.animation.AnimationTimer;
//import javafx.animation.PauseTransition;
//import javafx.animation.TranslateTransition;
//import javafx.beans.property.IntegerProperty;
//import javafx.geometry.Point2D;
//import javafx.scene.Scene;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.input.KeyCode;
//import javafx.scene.input.KeyEvent;
//import javafx.scene.layout.Pane;
//import javafx.scene.layout.StackPane;
//import javafx.scene.media.Media;
//import javafx.scene.media.MediaPlayer;
//import javafx.stage.Stage;
//import javafx.util.Duration;
//
//import java.nio.file.Paths;
//import java.util.List;
//import java.util.Map;
//
//public class AirWar {
//    private Point2D removeRocket;
//    private MediaPlayer planeSoundPlayer;
//    private boolean gameOverShown;
//    private int allEnem;
//    private ImageView selectedMissile;
//
//    public AirWar(Point2D removeRocket, MediaPlayer planeSoundPlayer, boolean gameOverShown, int allEnem, ImageView selectedMissile) {
//        this.removeRocket = removeRocket;
//        this.planeSoundPlayer = planeSoundPlayer;
//        this.gameOverShown = gameOverShown;
//        this.allEnem = allEnem;
//        this.selectedMissile = selectedMissile;
//    }
////
//    public void show(List<ImageView> planes, Map<TranslateTransition, ImageView> moves, Main mainApp, List<Point2D> missileStartPositions, IntegerProperty health, Stage stage, List<ImageView> missiles, Pane root, StackPane spp, IntegerProperty asset, IntegerProperty currentCoins) {
////        Pane root = new Pane();
//        //-------------------------------------------
//
//        planes.clear();
//        // هواپیما
//        ImageView plane = new ImageView(new Image("images/Picsart_25-08-21_16-00-52-271.png"));
//        plane.setFitWidth(50);
//        plane.setFitHeight(40);
//        plane.setLayoutX(-200);
//        plane.setLayoutY(200);
//        planes.add(plane);
//
//// حرکت هواپیما
//        TranslateTransition planeMove = new TranslateTransition(Duration.seconds(20), plane);
//        planeMove.setFromX(0);
//        planeMove.setToX(1500);
//        planeMove.setCycleCount(1);
//        moves.put(planeMove, plane);
////        planeMove.setOnFinished(e ->{
////            if(root.getChildren().contains(plane)){
////                health.set(health.get() - 1);
////                if(health.get() <= 33){
////
////                }
////            }
////        });
//
//        ImageView plane2 = new ImageView(new Image("images/Picsart_25-08-21_16-00-52-271.png"));
//        plane2.setFitWidth(50);
//        plane2.setFitHeight(40);
//        plane2.setLayoutX(-200);
//        plane2.setLayoutY(300);
//        planes.add(plane2);
//
//
//// حرکت هواپیما
//        TranslateTransition planeMove2 = new TranslateTransition(Duration.seconds(20), plane2);
//        planeMove2.setFromX(0);
//        planeMove2.setToX(1500);
//        planeMove2.setCycleCount(1);
//        moves.put(planeMove2, plane2);
//
//
//        ImageView plane22 = new ImageView(new Image("images/Picsart_25-08-21_16-00-52-271.png"));
//        plane22.setFitWidth(50);
//        plane22.setFitHeight(40);
//        plane22.setLayoutX(-200);
//        plane22.setLayoutY(300);
//        planes.add(plane22);
//
//
//// حرکت هواپیما
//        TranslateTransition planeMove22 = new TranslateTransition(Duration.seconds(4), plane22);
//        planeMove22.setFromX(0);
//        planeMove22.setToX(1500);
//        planeMove22.setCycleCount(1);
//        moves.put(planeMove22, plane22);
//
//
//        ImageView plane3 = new ImageView(new Image("images/Picsart_25-08-21_16-26-14-335.png"));
//        plane3.setRotate(90);
//        plane3.setFitWidth(60);
//        plane3.setFitHeight(50);
//        plane3.setLayoutX(-200);
//        plane3.setLayoutY(450);
//        planes.add(plane3);
//
//
//// حرکت هواپیما
//        TranslateTransition planeMove3 = new TranslateTransition(Duration.seconds(20), plane3);
//        planeMove3.setFromX(0);
//        planeMove3.setToX(1500);
//        planeMove3.setCycleCount(1);
//        moves.put(planeMove3, plane3);
//
//
//        ImageView plane32 = new ImageView(new Image("images/Picsart_25-08-21_16-26-14-335.png"));
//        plane32.setRotate(90);
//        plane32.setFitWidth(80);
//        plane32.setFitHeight(70);
//        plane32.setLayoutX(-200);
//        plane32.setLayoutY(450);
//        planes.add(plane32);
//
//
//// حرکت هواپیما
//        TranslateTransition planeMove32 = new TranslateTransition(Duration.seconds(20), plane32);
//        planeMove32.setFromX(0);
//        planeMove32.setToX(1500);
//        planeMove32.setCycleCount(1);
//        moves.put(planeMove32, plane32);
//
//
//        ImageView plane4 = new ImageView(new Image("images/Picsart_25-08-21_16-00-52-271.png"));
//        plane4.setFitWidth(50);
//        plane4.setFitHeight(40);
//        plane4.setLayoutX(-200);
//        plane4.setLayoutY(550);
//        planes.add(plane4);
//
//
//// حرکت هواپیما
//        TranslateTransition planeMove4 = new TranslateTransition(Duration.seconds(20), plane4);
//        planeMove4.setFromX(0);
//        planeMove4.setToX(1500);
//        planeMove4.setCycleCount(1);
//        moves.put(planeMove4, plane4);
//
//
//        ImageView plane5 = new ImageView(new Image("images/Picsart_25-08-21_16-00-52-271.png"));
//        plane5.setFitWidth(50);
//        plane5.setFitHeight(40);
//        plane5.setLayoutX(-200);
//        plane5.setLayoutY(650);
//        planes.add(plane5);
//
//
//// حرکت هواپیما
//        TranslateTransition planeMove5 = new TranslateTransition(Duration.seconds(20), plane5);
//        planeMove5.setFromX(0);
//        planeMove5.setToX(1500);
//        planeMove5.setCycleCount(1);
//        moves.put(planeMove5, plane5);
//
//
//        //-------------------------------------------
//        Media explosionSound2 = new Media(Paths.get("audios/big_explosion_sfx_2.mp3").toUri().toString());
//        MediaPlayer explosionSoundPlayer2 = AudioManager.getInstance().register(new MediaPlayer(explosionSound2));
//
//
//        PauseTransition delay4 = new PauseTransition(Duration.seconds(28));
//        delay4.setOnFinished(e -> {
//            planeMove32.play();
//
//            AnimationTimer checker = new AnimationTimer() {
//                @Override
//                public void handle(long now) {
//                    // چون حرکت با TranslateTransition هست
//                    double x = plane32.getLayoutX() + plane32.getTranslateX();
//                    double y = plane32.getLayoutY() + plane32.getTranslateY();
//
//                    // مثلا وقتی رسید به x=650 و y=450
//                    if (x >= 650 && Math.abs(y - 450) < 5) {
//
//                        ImageView explosion = new ImageView(new Image("images/firepng.parspng.com-6-300x300.png"));
//                        explosion.setFitWidth(50);
//                        explosion.setFitHeight(50);
//                        explosion.setLayoutX(660);
//                        explosion.setLayoutY(460);
//                        root.getChildren().add(explosion);
//                        explosionSoundPlayer2.play();
//                        PauseTransition pause2 = new PauseTransition(Duration.seconds(1.0));
//                        pause2.setOnFinished(ev -> {
//                            root.getChildren().remove(explosion);
//                        });
//                        mainApp.getGameManager().register(pause2);
//                        pause2.play();
//                        removeRocket = missileStartPositions.get(4);
//
//                        PauseTransition pause3 = new PauseTransition(Duration.seconds(1.5));
//                        pause3.setOnFinished(ev -> {
//                            ImageView explosion2 = new ImageView(new Image("images/towerDefense_tile136.png"));
//                            explosion2.setFitWidth(50);
//                            explosion2.setFitHeight(50);
//                            explosion2.setLayoutX(660);
//                            explosion2.setLayoutY(460);
//                            root.getChildren().add(explosion2);
//                        });
//                        mainApp.getGameManager().register(pause3);
//                        pause3.play();
//
//
//                        this.stop(); // فقط یکبار اجرا بشه
//                    }
//                }
//            };
//            mainApp.getGameManager().register(checker);
//            checker.start();
//
//        });
//        mainApp.getGameManager().register(delay4);
//
//        delay4.play();
//
//
//        PauseTransition delay10 = new PauseTransition(Duration.seconds(50));
//        delay10.setOnFinished(e -> planeMove22.play());
//        mainApp.getGameManager().register(delay10);
//        delay10.play();
//
//        PauseTransition delay6 = new PauseTransition(Duration.seconds(98));
//        delay6.setOnFinished(e -> planeMove3.play());
//        mainApp.getGameManager().register(delay6);
//        delay6.play();
//
//        Media AirRaidSirenSound = new Media(Paths.get("audios/Air Raid Siren with battlefield sound in the background.mp3").toUri().toString());
//        MediaPlayer AirRaidSirenSoundPlayer = AudioManager.getInstance().register(new MediaPlayer(AirRaidSirenSound));
//
//        Media planeSound = new Media(Paths.get("audios/in-the-F-14-Tomcat.mp3").toUri().toString());
//        planeSoundPlayer = (AudioManager.getInstance().register(new MediaPlayer(planeSound)));
//
//
//        PauseTransition delay = new PauseTransition(Duration.seconds(19));
//        delay.setOnFinished(e -> AirRaidSirenSoundPlayer.play());
//        mainApp.getGameManager().register(delay);
//        delay.play();
//
////        PauseTransition delay9 = new PauseTransition(Duration.seconds(79));
////        delay9.setOnFinished(e -> AirRaidSirenSoundPlayer.play());
////        delay9.play();
//
//// ۵6 ثانیه تأخیر قبل از شروع حرکت
//        PauseTransition delay2 = new PauseTransition(Duration.seconds(29));
//        delay2.setOnFinished(e -> {
//            planeMove32.play();
//
//        });
//        mainApp.getGameManager().register(delay2);
//        delay2.play();
//
//        PauseTransition delay5 = new PauseTransition(Duration.seconds(99));
//        delay5.setOnFinished(e -> {
//            planeMove.play();
//            planeMove2.play();
//            planeMove4.play();
//            planeMove5.play();
//        });
//        mainApp.getGameManager().register(delay5);
//        delay5.play();
//
//        PauseTransition delay8 = new PauseTransition(Duration.seconds(99));
//        delay8.setOnFinished(e -> planeSoundPlayer.play());
//        mainApp.getGameManager().register(delay8);
//        delay8.play();
//
//        PauseTransition delay3 = new PauseTransition(Duration.seconds(29));
//        delay3.setOnFinished(e -> planeSoundPlayer.play());
//        mainApp.getGameManager().register(delay3);
//        delay3.play();
//
//        root.getChildren().addAll(planes);
//
//        for (Map.Entry<TranslateTransition, ImageView> move : moves.entrySet()) {
//            move.getKey().setOnFinished(e -> {
//                if (root.getChildren().contains(move.getValue())) {
//                    health.set(health.get() - 1);
//                    root.getChildren().remove(move.getValue());
//                    if (health.get() <= (int) (allEnem * 0.8) && !gameOverShown) {
//                        gameOverShown = true;
//                        GameOver gameOver = new GameOver(mainApp);
//                        gameOver.show(stage);
//
//                    }
//                }
//            });
//        }
//
//        // مختصات اولیه موشک
//
//        double missileStartX = 1255;
//        double missileStartY = 203;
//
//
//// ساخت چند موشک
//        for (int i = 0; i < missileStartPositions.size(); i++) {
//            if (!missileStartPositions.get(i).equals(removeRocket)) {
//                Image missileImg = new Image("images/towerDefense_tile251.png");
//                ImageView missile = new ImageView(missileImg);
//                missile.setRotate(270);
//                missile.setFitWidth(50);
//                missile.setFitHeight(50);
//
//                Point2D startPos = missileStartPositions.get(i);
//                missile.setLayoutX(startPos.getX());
//                missile.setLayoutY(startPos.getY());
//
//
//                // ذخیره موقعیت اولیه در UserData
////            missile.setUserData(new Point2D(missileStartX, currentMissileStartY));
//
////            int index = i;
//                // انتخاب موشک با کلیک
//                missile.setOnMouseClicked(e -> {
//                    selectedMissile = missile;
//                    System.out.println("موشک شماره " + (missiles.indexOf(missile) + 1) + " انتخاب شد!");
//
//                    missiles.forEach(m -> m.setStyle(""));
//                    missile.setStyle("-fx-effect: dropshadow(gaussian, lime, 20, 0.5, 0, 0);");
//
////                pane.requestFocus();
//                });
//
//                missiles.add(missile);
//                root.getChildren().add(missile);
//            }
//
////            missile.toFront();
//        }
//
//
//        spp.addEventHandler(KeyEvent.KEY_PRESSED, event -> {
//            if (event.getCode() == KeyCode.SPACE && selectedMissile != null) {
//                shootMissile(root, selectedMissile, missiles, missileStartPositions, planes, mainApp, asset, currentCoins);
////                    missileInMotion = true;
//            } else {
//                System.out.println("هیچ موشکی انتخاب نشده!");
//            }
//        });
//
//        spp.requestFocus();
//
////        return selectedMissile;
//    }
//
//    private void shootMissile(Pane root, ImageView missile, List<ImageView> missiles, List<Point2D> missileStartPositions, List<ImageView> planes, Main mainApp, IntegerProperty asset, IntegerProperty currentCoins) {
////        if (missileInMotion) {
////            System.out.println("یک موشک در حال حرکت است، لطفا صبر کنید!");
////            return;
////        }
//
////        missileInMotion = true;
//
//        Media rocketSound = new Media(Paths.get("audios/missile launch sound.mp3").toUri().toString());
//        MediaPlayer rocketSoundPlayer = AudioManager.getInstance().register(new MediaPlayer(rocketSound));
//        rocketSoundPlayer.play();
//
//        // پیدا کردن موقعیت اولیه این موشک خاص
//        int missileIndex = missiles.indexOf(missile);
//        Point2D startPosition = missileStartPositions.get(missileIndex);
//        double startX = startPosition.getX();
//        double startY = startPosition.getY();
//
//        // حرکت موشک
//        TranslateTransition missileMove = new TranslateTransition(Duration.seconds(3), missile);
//        missileMove.setFromX(0);
//        missileMove.setToX(-1300);
//
//        Media explosionSound = new Media(Paths.get("audios/big_explosion_sfx_2.mp3").toUri().toString());
//        MediaPlayer explosionSoundPlayer = AudioManager.getInstance().register(new MediaPlayer(explosionSound));
//
//        // چک برخورد
//        AnimationTimer collisionCheck = new AnimationTimer() {
//            private boolean planeDestroyed = false;
//
//            @Override
//            public void handle(long now) {
//                for (int i = 0; i < planes.size(); i++) {
//                    ImageView plane = planes.get(i);
//
//                    // اگر هواپیما قبلاً نابود شده، چیزی چک نکن
//                    if (planeDestroyed) {
//                        return;
//                    }
//
//                    // اگر هواپیما وجود نداره (ممکنه از جای دیگه حذف شده باشه)
//                    if (!root.getChildren().contains(plane)) {
////                        planeDestroyed = true;
////                        this.stop();
////                        return;
//                        continue;
//                    }
//
//                    if (missile.getBoundsInParent().intersects(plane.getBoundsInParent())) {
//                        explosionSoundPlayer.play();
//                        if (planeSoundPlayer != null) {
//                            planeSoundPlayer.pause();
//                        }
//
//                        System.out.println("برخورد!");
//                        planeDestroyed = true;
//                        asset.set(asset.get() + 5);
//                        currentCoins.set(currentCoins.get() + 5);
//                        // حذف هواپیما
//                        root.getChildren().remove(plane);
//                        missileMove.stop();
//
//                        // متوقف کردن collision check
//                        this.stop();
//
//                        // ریست کردن موشک
//                        resetMissile(missile, startX, startY);
//                    }
//                }
//            }
//        };
//
//
//        missileMove.setOnFinished(ev -> {
//            collisionCheck.stop();
//            resetMissile(missile, startX, startY);
//        });
//
//        missileMove.play();
//        mainApp.getGameManager().register(collisionCheck);
//        collisionCheck.start();
//    }
//
//    private void resetMissile(ImageView missile, double startX, double startY) {
//        missile.setTranslateX(0);
//        missile.setTranslateY(0);
//        missile.setLayoutX(startX);
//        missile.setLayoutY(startY);
//
////        missileInMotion = false;
//    }
//}
