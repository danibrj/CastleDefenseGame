//import javafx.animation.AnimationTimer;
//import javafx.animation.KeyFrame;
//import javafx.animation.PauseTransition;
//import javafx.animation.Timeline;
//import javafx.beans.property.IntegerProperty;
//import javafx.geometry.Bounds;
//import javafx.geometry.Point2D;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.layout.Pane;
//import javafx.scene.media.Media;
//import javafx.scene.media.MediaPlayer;
//import javafx.stage.Stage;
//import javafx.util.Duration;
//
//import java.awt.*;
//import java.nio.file.Paths;
//import java.util.Iterator;
//import java.util.List;
//import java.util.Random;
//
//public class Soldiers {
//    private boolean gameOverShown;
//    private int allEnem;
//
//    public Soldiers(boolean gameOverShown, int allEnem) {
//        this.gameOverShown = gameOverShown;
//        this.allEnem = allEnem;
//    }
//
//    public Pane show(IntegerProperty health, List<List<Point>> allPaths, Random random, int TILE_SIZE, Main mainApp, Stage stage, List<ImageView> speedImage, List<ImageView> minesImage, IntegerProperty asset, IntegerProperty currentCoins) {
//        String[] soldierImages = {
//                "images/towerDefense_tile245.png",
//                "images/towerDefense_tile246.png",
//                "images/towerDefense_tile247.png",
//                "images/towerDefense_tile248.png"
//        };
//
//        Pane pane = new Pane();
//
//        final int[] soldiersSpawned = {0};
//        int soldiersPerWave = 10; // تعداد سرباز در هر موج
//        int allEnemy = 30;
//        if ("Intermediate".equalsIgnoreCase(gameLevel)) {
//            soldiersPerWave = 15;
//            allEnemy = 45;
//
//        } else if ("Hard".equalsIgnoreCase(gameLevel)) {
//            soldiersPerWave = 20;
//            allEnemy = 60;
//        }
//
//
//
//        int finalAllEnemies = allEnemy;
//        allEnem = finalAllEnemies;
//        health.set(finalAllEnemies);
//        int finalSoldiersPerWave = soldiersPerWave;
//
//        int delayBetweenWaves = 50;  // فاصله بین موج‌ها (ثانیه)
//        int totalWaves = 3;          // تعداد کل موج‌ها
//
//        Runnable startWave = new Runnable() {
//            int currentWave = 0;
//
//            @Override
//            public void run() {
//                if (currentWave >= totalWaves) {
//                    System.out.println(" همه موج‌ها تموم شدن!");
//                    return;
//                }
//
//                System.out.println(" Wave " + (currentWave + 1) + " شروع شد!");
//
//                Timeline spawner = new Timeline(new KeyFrame(Duration.seconds(2.0), e -> {
//                    int index = soldiersSpawned[0] % soldierImages.length;
//
//                    Image soldierImg = new Image(soldierImages[index]);
//                    ImageView soldier = new ImageView(soldierImg);
//                    soldier.setFitWidth(40);
//                    soldier.setFitHeight(40);
//                    pane.getChildren().add(soldier);
//                    soldier.setUserData("enemy");
//                    pane.setMouseTransparent(true);
//
//                    // انتخاب مسیر تصادفی
//                    List<Point> path = allPaths.get(random.nextInt(allPaths.size()));
//
//                    if (!path.isEmpty()) {
//                        soldier.setLayoutX(path.get(0).x * TILE_SIZE);
//                        soldier.setLayoutY(path.get(0).y * TILE_SIZE + (TILE_SIZE - soldier.getFitHeight()) / 2);
//                    }
//
//                    AnimationTimer timer = new AnimationTimer() {
//                        int currentTargetIndex = 1;
//                        double speed = 0.3;
//
//                        @Override
//                        public void handle(long now) {
//
//                            if (gameOverShown) {
//                                this.stop();
//                                return;
//                            }
//
//                            if (currentTargetIndex >= path.size()) {
//                                // یعنی سرباز رسید ته مسیر → فرار کرد
//                                health.set(health.get() - 1);
//
//                                System.out.println(" سرباز وارد قلعه شد!");
//
//                                // حذف سرباز
//                                pane.getChildren().remove(soldier);
//                                this.stop();
//
//                                // شرط پایان بازی
//                                if (health.get() <= (int) (allEnem * 0.8) && !gameOverShown) {
//                                    gameOverShown = true;
//                                    GameOver gameOver = new GameOver(mainApp);
//                                    gameOver.show(stage); // همون استیج اصلی
//                                }
//                                return;
//                            }
//
//                            Point target = path.get(currentTargetIndex);
//                            double targetX = target.x * TILE_SIZE + TILE_SIZE / 2 - soldier.getFitWidth() / 2;
//                            double targetY = target.y * TILE_SIZE + TILE_SIZE / 2 - soldier.getFitHeight() / 2;
//
//                            double dx = targetX - soldier.getLayoutX();
//                            double dy = targetY - soldier.getLayoutY();
//                            double distance = Math.sqrt(dx * dx + dy * dy);
//
//                            if (distance < speed) {
//                                soldier.setLayoutX(targetX);
//                                soldier.setLayoutY(targetY);
//                                currentTargetIndex++;
//                            } else {
//                                soldier.setLayoutX(soldier.getLayoutX() + (dx / distance) * speed);
//                                soldier.setLayoutY(soldier.getLayoutY() + (dy / distance) * speed);
//                            }
//
//                            // زاویه‌ی حرکت
//                            double targetAngle = Math.toDegrees(Math.atan2(dy, dx));
//                            double currentAngle = soldier.getRotate();
//
//                            // اختلاف زاویه (normalize به بازه‌ی -180 تا 180)
//                            double delta = targetAngle - currentAngle;
//                            if (delta > 180) delta -= 360;
//                            if (delta < -180) delta += 360;
//
//                            // مقدار کوچیک از اختلاف رو اعمال کن → نرم شدن چرخش
//                            double rotationSpeed = 5; // هر بار نهایتاً 5 درجه تغییر کنه
//                            if (Math.abs(delta) < rotationSpeed) {
//                                soldier.setRotate(targetAngle); // تقریباً رسیدیم
//                            } else {
//                                soldier.setRotate(currentAngle + Math.signum(delta) * rotationSpeed);
//                            }
//
//                            // --- بررسی برخورد با مین کندکننده ---
//                            for (ImageView slowMine : speedImage) {
//
//                                Bounds soldierBounds = soldier.localToScene(soldier.getBoundsInLocal());
//                                Bounds slowMineBounds = slowMine.localToScene(slowMine.getBoundsInLocal());
//
//                                if (soldierBounds.intersects(slowMineBounds)) {
//
//                                    // اگه الان سرباز قبلاً کند نشده
//                                    if (!"slowed".equals(soldier.getProperties().get("slowStatus"))) {
//                                        System.out.println("سرباز به مین کندکننده رسید!");
//
//                                        // فلگ برای جلوگیری از تکرار بی‌نهایت
//                                        soldier.getProperties().put("slowStatus", "slowed");
//
//                                        // ذخیره سرعت اصلی سرباز
//                                        double originalSpeed = speed;
//
//                                        // نصف کردن سرعت
//                                        speed = speed * 0.5;
//
//                                        // بعد از 5 ثانیه برگردوندن سرعت
//                                        PauseTransition backToNormal = new PauseTransition(Duration.seconds(5));
//                                        backToNormal.setOnFinished(ev -> {
//                                            speed = originalSpeed;
//                                            soldier.getProperties().remove("slowStatus");
//                                            System.out.println("سرعت سرباز به حالت عادی برگشت.");
//                                        });
//                                        backToNormal.play();
//                                    }
//                                }
//                            }
//
//
//                            // بررسی برخورد با مین
//                            Iterator<ImageView> iterator = minesImage.iterator();
//                            while (iterator.hasNext()) {
//                                ImageView mine = iterator.next();
//
//                                if (!"active".equals(mine.getUserData())) {
//                                    continue;
//                                }
//
//                                Point2D soldierPos = soldier.localToScene(0, 0);
//                                Point2D minePos = mine.localToScene(0, 0);
//
//                                int soldierTileX = (int) (soldierPos.getX() / TILE_SIZE);
//                                int soldierTileY = (int) (soldierPos.getY() / TILE_SIZE);
//
//                                int mineTileX = (int) (minePos.getX() / TILE_SIZE);
//                                int mineTileY = (int) (minePos.getY() / TILE_SIZE);
//
//                                if (soldierTileX == mineTileX && soldierTileY == mineTileY) {
//                                    System.out.println(" سرباز به مین برخورد کرد!");
//                                    this.stop();
//                                    pane.getChildren().remove(soldier);
//
//                                    asset.set(asset.get() + 2);
//                                    currentCoins.set(currentCoins.get() + 2);
//
//                                    Media mineSound = new Media(Paths.get("audios/1629287032_B1yS9.mp3").toUri().toString());
//                                    MediaPlayer mpmines = AudioManager.getInstance().register(new MediaPlayer(mineSound));
//                                    mpmines.play();
//
//                                    // مین منفجر بشه
//                                    mine.setUserData("exploded");
//                                    mine.setImage(new Image("images/towerDefense_tile021.png"));
//
//                                    iterator.remove();
//
//                                    PauseTransition pause = new PauseTransition(Duration.seconds(0.5));
//                                    pause.setOnFinished(ev -> {
//                                        pane.getChildren().remove(mine);
//                                    });
//                                    mainApp.getGameManager().register(pause);
//                                    pause.play();
//
//                                    break;
//                                }
//                            }
//                        }
//                    };
//                    mainApp.getGameManager().register(timer);
//                    timer.start();
//
//                    soldiersSpawned[0]++;
//                }));
//
//                spawner.setCycleCount(finalSoldiersPerWave); // سربازهای این موج
//                spawner.setOnFinished(ev -> {
//                    System.out.println("Wave " + (currentWave + 1) + " تموم شد!");
//                    currentWave++;
//
//                    // بعد از پایان موج، 20 ثانیه صبر کن تا بعدی شروع بشه
//                    PauseTransition pause = new PauseTransition(Duration.seconds(delayBetweenWaves));
//                    pause.setOnFinished(ev2 -> this.run());
//                    pause.play();
//                });
//                spawner.play();
//            }
//        };
//
//        // شروع موج اول
//        startWave.run();
//
//        return pane;
//    }
//}
//
