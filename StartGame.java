import javafx.animation.*;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.geometry.*;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.awt.Point;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;

public class StartGame {

    private Main mainApp;

    public StartGame(Main mainApp) { // ← کانستراکتور برای گرفتن Main
        this.mainApp = mainApp;
    }


    private static final int TILE_SIZE = 50;
    private List<ImageView> minesImage = new ArrayList<>();
    private List<ImageView> speedImage = new ArrayList<>();

    private final Random random = new Random();
    private IntegerProperty asset = new SimpleIntegerProperty(10);
    private ImageView selectedMissile = null;
    private boolean missileInMotion = false;
    private List<ImageView> missiles = new ArrayList<>();
    private Point2D removeRocket;
    private List<Point2D> missileStartPositions = new ArrayList<>(Arrays.asList(
            new Point2D(1255, 203),   // موشک 1
            new Point2D(1255, 303),    // موشک 2
            new Point2D(1255, 553),    // موشک 3
            new Point2D(1255, 653),    // موشک 4
            new Point2D(657, 453)
//            new Point2D(1255, 203),
//            new Point2D(1255, 203),
//            new Point2D(1255, 203)// موشک 5
    ));

    private double mouseX, mouseY;
    private double zoomFactor = 1.0;
    private int count;
    private List<ImageView> planes = new ArrayList<>();
    private MediaPlayer planeSoundPlayer;
    private int allEnem;
    private IntegerProperty health = new SimpleIntegerProperty();
    private Map<TranslateTransition, ImageView> moves = new HashMap<>();
    private boolean gameOverShown = false;

    private IntegerProperty currentCoins = new SimpleIntegerProperty(15);
    private int maxCoins = 100;

    private ImageView selectedTower = null;


    //    private AudioManager audioManager;
//
//    public AudioManager getAudioManager() {
//        return audioManager;
//    }
    // مسیرهای مختلف
    private final List<List<Point>> allPaths = Arrays.asList(
            Arrays.asList(new Point(3, 18), new Point(3, 17), new Point(3, 16), new Point(4, 16),
                    new Point(5, 16), new Point(6, 16), new Point(7, 16), new Point(7, 15),
                    new Point(7, 14), new Point(8, 14), new Point(9, 14), new Point(10, 14),
                    new Point(11, 14), new Point(12, 14), new Point(13, 14), new Point(14, 14),
                    new Point(15, 14), new Point(16, 14), new Point(17, 14), new Point(18, 14),
                    new Point(19, 14), new Point(20, 14), new Point(21, 14), new Point(22, 14),
                    new Point(23, 14), new Point(23, 13), new Point(23, 12), new Point(23, 11),
                    new Point(23, 10), new Point(23, 9), new Point(24, 9), new Point(25, 9),
                    new Point(26, 9)),
            Arrays.asList(new Point(3, 0), new Point(3, 1), new Point(3, 2), new Point(4, 2),
                    new Point(5, 2), new Point(6, 2), new Point(7, 2), new Point(7, 3),
                    new Point(7, 4), new Point(8, 4), new Point(9, 4), new Point(10, 4),
                    new Point(11, 4), new Point(12, 4), new Point(13, 4), new Point(14, 4),
                    new Point(15, 4), new Point(16, 4), new Point(17, 4), new Point(18, 4),
                    new Point(19, 4), new Point(20, 4), new Point(21, 4), new Point(22, 4),
                    new Point(23, 4), new Point(23, 5), new Point(23, 6), new Point(23, 7),
                    new Point(23, 8), new Point(24, 8), new Point(25, 8),
                    new Point(26, 8)),
            Arrays.asList(new Point(2, 18), new Point(2, 17), new Point(2, 16), new Point(2, 15),
                    new Point(2, 14), new Point(2, 13), new Point(2, 12), new Point(2, 11),
                    new Point(3, 11), new Point(4, 11), new Point(5, 11), new Point(6, 11),
                    new Point(7, 11), new Point(7, 12), new Point(7, 13), new Point(8, 13),
                    new Point(9, 13), new Point(10, 13), new Point(11, 13), new Point(12, 13),
                    new Point(13, 13), new Point(14, 13), new Point(15, 13), new Point(16, 13),
                    new Point(17, 13), new Point(18, 13), new Point(19, 13), new Point(20, 13),
                    new Point(21, 13), new Point(22, 13), new Point(22, 12), new Point(22, 11),
                    new Point(22, 10), new Point(22, 9), new Point(23, 9), new Point(24, 9),
                    new Point(25, 9), new Point(26, 9)),
            Arrays.asList(new Point(2, 0), new Point(2, 1), new Point(2, 2), new Point(2, 3),
                    new Point(2, 4), new Point(2, 5), new Point(2, 6), new Point(2, 7),
                    new Point(3, 7), new Point(4, 7), new Point(5, 7), new Point(6, 7),
                    new Point(7, 7), new Point(7, 6), new Point(7, 5), new Point(8, 5),
                    new Point(9, 5), new Point(10, 5), new Point(11, 5), new Point(12, 5),
                    new Point(13, 5), new Point(14, 5), new Point(15, 5), new Point(16, 5),
                    new Point(17, 5), new Point(18, 5), new Point(19, 5), new Point(20, 5),
                    new Point(21, 5), new Point(22, 5), new Point(22, 6), new Point(22, 7),
                    new Point(22, 8), new Point(23, 8), new Point(24, 8),
                    new Point(25, 8), new Point(26, 8))
    );
//    private List<AnimationTimer> timers = new ArrayList<>();
//    private List<Timeline> timelines = new ArrayList<>();
//
//    public void registerTimer(AnimationTimer timer) {
//        timers.add(timer);
//    }
//
//    public void registerTimeline(Timeline timeline) {
//        timelines.add(timeline);
//    }
//
//    public void stopGame() {
//        for (AnimationTimer t : timers) {
//            t.stop();
//        }
//        timers.clear();
//
//        for (Timeline tl : timelines) {
//            tl.stop();
//        }
//        timelines.clear();
//
//        AudioManager.getInstance().stopAll(); // قطع همه صداها
//    }


    void startGameWithMap(String[][] map, Stage stage, String gameLevel) {

        stage.setResizable(false);

        GridPane grid = new GridPane();
        grid.getStyleClass().add("map-border");

        // --- داده‌های شما (همان‌طور که بودند) ---
        Set<Point> points = Set.of(
                new Point(12, 13), new Point(12, 16), new Point(12, 20),
                new Point(15, 11), new Point(15, 15), new Point(15, 19), new Point(11, 21),
                new Point(6, 13), new Point(6, 16), new Point(6, 20),
                new Point(3, 11), new Point(3, 15), new Point(3, 19), new Point(8, 21)

        );

        Set<Point> points2 = Set.of(
                new Point(12, 9), new Point(6, 9)
        );

        Set<Point> Points2 = Set.of(
                new Point(4, 5), new Point(5, 5), new Point(13, 5), new Point(14, 5),
                new Point(4, 4), new Point(5, 4), new Point(13, 4), new Point(14, 4)
        );

        Set<Point> pointsTree = Set.of(
                new Point(7, 26), new Point(7, 25), new Point(7, 24),
                new Point(10, 26), new Point(10, 25), new Point(10, 24),
                new Point(6, 24), new Point(5, 24), new Point(4, 24), new Point(3, 24),
                new Point(2, 24), new Point(1, 24), new Point(0, 24),
                new Point(11, 24), new Point(12, 24), new Point(13, 24), new Point(14, 24),
                new Point(15, 24), new Point(16, 24), new Point(17, 24), new Point(18, 24)
        );

        Set<Point> padafands = Set.of(
                new Point(9, 13), new Point(4, 25), new Point(6, 25),
                new Point(11, 25), new Point(13, 25)
        );

        Set<Point> padafands2 = Set.of(new Point(8, 16), new Point(10, 16));

        Set<Point> pTrees = Set.of(
                new Point(6, 17), new Point(6, 18), new Point(6, 19), new Point(6, 21),
                new Point(12, 17), new Point(12, 18), new Point(12, 19), new Point(12, 21)
        );

        Set<Point> pTrees2 = Set.of(new Point(6, 15), new Point(6, 14), new Point(12, 15), new Point(12, 14));

        List<Point> mines = new ArrayList<>(List.of(
                new Point(5, 9), new Point(4, 7), new Point(4, 14), new Point(4, 17), new Point(4, 21), new Point(5, 16), new Point(14, 12), new Point(13, 10), new Point(14, 17), new Point(13, 16),
                new Point(4, 2), new Point(15, 2), new Point(11, 4), new Point(7, 4), new Point(8, 24), new Point(9, 24), new Point(6, 23), new Point(11, 23), new Point(14, 21), new Point(19, 21)
        ));

        List<Point> speeds = new ArrayList<>(List.of(
                new Point(4, 15), new Point(14, 13)
        ));

//        List<Point> path = List.of(
//                new Point(2, 18), new Point(2, 17), new Point(2, 16), new Point(2, 15),
//                new Point(2, 14), new Point(2, 13), new Point(2, 12), new Point(2, 11),
//                new Point(3, 11), new Point(4, 11), new Point(5, 11), new Point(6, 11),
//                new Point(7, 11), new Point(7, 12), new Point(7, 13), new Point(8, 13),
//                new Point(9, 13), new Point(10, 13), new Point(11, 13), new Point(12, 13),
//                new Point(13, 13), new Point(14, 13), new Point(15, 13), new Point(16, 13),
//                new Point(17, 13), new Point(18, 13), new Point(19, 13), new Point(20, 13),
//                new Point(21, 13), new Point(22, 13), new Point(22, 12), new Point(22, 11),
//                new Point(22, 10), new Point(22, 9), new Point(23, 9), new Point(24, 9),
//                new Point(25, 9), new Point(26, 9)
//        );

        Point forWar = new Point(0, 14);
        Point ps3 = new Point(10, 13);

        // --- حلقه‌ی اصلی: فقط ایجاد کاشی و صدا زدن helperها ---
        for (int row = 0; row < map.length; row++) {
            for (int col = 0; col < map[0].length; col++) {
                String type = map[row][col];
                StackPane tileStack = createBaseTile(type);

                Point currentPoint = new Point(row, col);

                Point ppp = new Point(9, 13);

                if (speeds.contains(currentPoint)) addSpeed(tileStack);
//                if (forWar.equals(currentPoint)) addWarButton(tileStack);
                if (mines.contains(currentPoint)) addMine(tileStack);
                if (pTrees2.contains(currentPoint)) addPTrees2(tileStack);
                if (padafands.contains(currentPoint)) addPadafand(tileStack, false);
                if (padafands2.contains(currentPoint)) addPadafand(tileStack, true);
                if (pTrees.contains(currentPoint)) addPTrees(tileStack);
                if (currentPoint.equals(ps3)) addSpecial(tileStack);
                if (pointsTree.contains(currentPoint)) addPointsTree(tileStack);

                if (points.contains(currentPoint) || Points2.contains(currentPoint) || points2.contains(currentPoint)) {
                    addBuildableTile(tileStack, currentPoint, points, points2);
                } else {
                    // حتی اگر buildable نیست، یک finalTowerImg خالی اضافه می‌کنیم تا محل برای جایگزینی وجود داشته باشد
                    ImageView fv = new ImageView();
                    fv.setFitWidth(TILE_SIZE);
                    fv.setFitHeight(TILE_SIZE);
                    fv.setVisible(false);
                    tileStack.getChildren().add(fv);
                }

                grid.add(tileStack, col, row);
            }
        }

        Media sound = new Media(Paths.get("audios/Dramatic Horn Sound Effect.mp3").toUri().toString());
        MediaPlayer mediaPlayer = AudioManager.getInstance().register(new MediaPlayer(sound));
        Media sound2 = new Media(Paths.get("audios/war effect.mp3").toUri().toString());
        MediaPlayer mediaPlayer2 = AudioManager.getInstance().register(new MediaPlayer(sound2));
        Media sound3 = new Media(Paths.get("audios/war.mp3").toUri().toString());
        MediaPlayer mediaPlayer3 = AudioManager.getInstance().register(new MediaPlayer(sound3));
        mediaPlayer3.setVolume(0.1);
        mediaPlayer.play();
//        mediaPlayer.setOnEndOfMedia(() -> {
//            mediaPlayer2.play();
//            mediaPlayer3.play();
//        });

        // --- سرباز: خارج از حلقه، یک نمونه تنها ---
        String[] soldierImages = {
                "images/towerDefense_tile245.png",
                "images/towerDefense_tile246.png",
                "images/towerDefense_tile247.png",
                "images/towerDefense_tile248.png"
        };

        Pane pane = new Pane();

        final int[] soldiersSpawned = {0};
        int soldiersPerWave = 10; // تعداد سرباز در هر موج
        int allEnemy = 30;
        if ("Intermediate".equalsIgnoreCase(gameLevel)) {
            soldiersPerWave = 15;
            allEnemy = 45;

        } else if ("Hard".equalsIgnoreCase(gameLevel)) {
            soldiersPerWave = 20;
            allEnemy = 60;
        }

        int delayBetweenWaves = 50;  // فاصله بین موج‌ها (ثانیه)
        int totalWaves = 3;          // تعداد کل موج‌ها

        int finalAllEnemies = allEnemy;
        allEnem = finalAllEnemies;
        health.set(finalAllEnemies);
        int finalSoldiersPerWave = soldiersPerWave;
        Runnable startWave = new Runnable() {
            int currentWave = 0;

            @Override
            public void run() {
                if (currentWave >= totalWaves) {
                    System.out.println(" همه موج‌ها تموم شدن!");
                    return;
                }

                System.out.println(" Wave " + (currentWave + 1) + " شروع شد!");

                Timeline spawner = new Timeline(new KeyFrame(Duration.seconds(2.0), e -> {
                    int index = soldiersSpawned[0] % soldierImages.length;

                    Image soldierImg = new Image(soldierImages[index]);
                    ImageView soldier = new ImageView(soldierImg);
                    soldier.setFitWidth(40);
                    soldier.setFitHeight(40);
                    pane.getChildren().add(soldier);
                    soldier.setUserData("enemy");
                    pane.setMouseTransparent(true);

                    // انتخاب مسیر تصادفی
                    List<Point> path = allPaths.get(random.nextInt(allPaths.size()));

                    if (!path.isEmpty()) {
                        soldier.setLayoutX(path.get(0).x * TILE_SIZE);
                        soldier.setLayoutY(path.get(0).y * TILE_SIZE + (TILE_SIZE - soldier.getFitHeight()) / 2);
                    }

                    AnimationTimer timer = new AnimationTimer() {
                        int currentTargetIndex = 1;
                        double speed = 0.3;

                        @Override
                        public void handle(long now) {

                            if (gameOverShown) {
                                this.stop();
                                return;
                            }

                            if (currentTargetIndex >= path.size()) {
                                // یعنی سرباز رسید ته مسیر → فرار کرد
                                health.set(health.get() - 1);

                                System.out.println(" سرباز وارد قلعه شد!");

                                // حذف سرباز
                                pane.getChildren().remove(soldier);
                                this.stop();

                                // شرط پایان بازی
                                if (health.get() <= (int) (allEnem * 0.8) && !gameOverShown) {
                                    gameOverShown = true;
                                    GameOver gameOver = new GameOver(mainApp);
                                    gameOver.show(stage); // همون استیج اصلی
                                }
                                return;
                            }

                            Point target = path.get(currentTargetIndex);
                            double targetX = target.x * TILE_SIZE + TILE_SIZE / 2 - soldier.getFitWidth() / 2;
                            double targetY = target.y * TILE_SIZE + TILE_SIZE / 2 - soldier.getFitHeight() / 2;

                            double dx = targetX - soldier.getLayoutX();
                            double dy = targetY - soldier.getLayoutY();
                            double distance = Math.sqrt(dx * dx + dy * dy);

                            if (distance < speed) {
                                soldier.setLayoutX(targetX);
                                soldier.setLayoutY(targetY);
                                currentTargetIndex++;
                            } else {
                                soldier.setLayoutX(soldier.getLayoutX() + (dx / distance) * speed);
                                soldier.setLayoutY(soldier.getLayoutY() + (dy / distance) * speed);
                            }

                            // زاویه‌ی حرکت
                            double targetAngle = Math.toDegrees(Math.atan2(dy, dx));
                            double currentAngle = soldier.getRotate();

                            // اختلاف زاویه (normalize به بازه‌ی -180 تا 180)
                            double delta = targetAngle - currentAngle;
                            if (delta > 180) delta -= 360;
                            if (delta < -180) delta += 360;

                            // مقدار کوچیک از اختلاف رو اعمال کن → نرم شدن چرخش
                            double rotationSpeed = 5; // هر بار نهایتاً 5 درجه تغییر کنه
                            if (Math.abs(delta) < rotationSpeed) {
                                soldier.setRotate(targetAngle); // تقریباً رسیدیم
                            } else {
                                soldier.setRotate(currentAngle + Math.signum(delta) * rotationSpeed);
                            }

                            // --- بررسی برخورد با مین کندکننده ---
                            for (ImageView slowMine : speedImage) {

                                Bounds soldierBounds = soldier.localToScene(soldier.getBoundsInLocal());
                                Bounds slowMineBounds = slowMine.localToScene(slowMine.getBoundsInLocal());

                                if (soldierBounds.intersects(slowMineBounds)) {

                                    // اگه الان سرباز قبلاً کند نشده
                                    if (!"slowed".equals(soldier.getProperties().get("slowStatus"))) {
                                        System.out.println("سرباز به مین کندکننده رسید!");

                                        // فلگ برای جلوگیری از تکرار بی‌نهایت
                                        soldier.getProperties().put("slowStatus", "slowed");

                                        // ذخیره سرعت اصلی سرباز
                                        double originalSpeed = speed;

                                        // نصف کردن سرعت
                                        speed = speed * 0.5;

                                        // بعد از 5 ثانیه برگردوندن سرعت
                                        PauseTransition backToNormal = new PauseTransition(Duration.seconds(5));
                                        backToNormal.setOnFinished(ev -> {
                                            speed = originalSpeed;
                                            soldier.getProperties().remove("slowStatus");
                                            System.out.println("سرعت سرباز به حالت عادی برگشت.");
                                        });
                                        backToNormal.play();
                                    }
                                }
                            }


                            // بررسی برخورد با مین
                            Iterator<ImageView> iterator = minesImage.iterator();
                            while (iterator.hasNext()) {
                                ImageView mine = iterator.next();

                                if (!"active".equals(mine.getUserData())) {
                                    continue;
                                }

                                Point2D soldierPos = soldier.localToScene(0, 0);
                                Point2D minePos = mine.localToScene(0, 0);

                                int soldierTileX = (int) (soldierPos.getX() / TILE_SIZE);
                                int soldierTileY = (int) (soldierPos.getY() / TILE_SIZE);

                                int mineTileX = (int) (minePos.getX() / TILE_SIZE);
                                int mineTileY = (int) (minePos.getY() / TILE_SIZE);

                                if (soldierTileX == mineTileX && soldierTileY == mineTileY) {
                                    System.out.println(" سرباز به مین برخورد کرد!");
                                    this.stop();
                                    pane.getChildren().remove(soldier);

                                    asset.set(asset.get() + 2);
                                    currentCoins.set(currentCoins.get() + 2);

                                    Media mineSound = new Media(Paths.get("audios/1629287032_B1yS9.mp3").toUri().toString());
                                    MediaPlayer mpmines = AudioManager.getInstance().register(new MediaPlayer(mineSound));
                                    mpmines.play();

                                    // مین منفجر بشه
                                    mine.setUserData("exploded");
                                    mine.setImage(new Image("images/towerDefense_tile021.png"));

                                    iterator.remove();

                                    PauseTransition pause = new PauseTransition(Duration.seconds(0.5));
                                    pause.setOnFinished(ev -> {
                                        pane.getChildren().remove(mine);
                                    });
                                    mainApp.getGameManager().register(pause);
                                    pause.play();

                                    break;
                                }
                            }
                        }
                    };
                    mainApp.getGameManager().register(timer);
                    timer.start();

                    soldiersSpawned[0]++;
                }));

                spawner.setCycleCount(finalSoldiersPerWave); // سربازهای این موج
                spawner.setOnFinished(ev -> {
                    System.out.println("Wave " + (currentWave + 1) + " تموم شد!");
                    currentWave++;

                    // بعد از پایان موج، 20 ثانیه صبر کن تا بعدی شروع بشه
                    PauseTransition pause = new PauseTransition(Duration.seconds(delayBetweenWaves));
                    pause.setOnFinished(ev2 -> this.run());
                    pause.play();
                });
                spawner.play();
            }
        };

        // شروع موج اول
        startWave.run();


        Pane root = new Pane();
        //-------------------------------------------

        planes.clear();
        // هواپیما
        ImageView plane = new ImageView(new Image("images/Picsart_25-08-21_16-00-52-271.png"));
        plane.setFitWidth(50);
        plane.setFitHeight(40);
        plane.setLayoutX(-200);
        plane.setLayoutY(200);
        planes.add(plane);

// حرکت هواپیما
        TranslateTransition planeMove = new TranslateTransition(Duration.seconds(20), plane);
        planeMove.setFromX(0);
        planeMove.setToX(1500);
        planeMove.setCycleCount(1);
        moves.put(planeMove, plane);
//        planeMove.setOnFinished(e ->{
//            if(root.getChildren().contains(plane)){
//                health.set(health.get() - 1);
//                if(health.get() <= 33){
//
//                }
//            }
//        });

        ImageView plane2 = new ImageView(new Image("images/Picsart_25-08-21_16-00-52-271.png"));
        plane2.setFitWidth(50);
        plane2.setFitHeight(40);
        plane2.setLayoutX(-200);
        plane2.setLayoutY(300);
        planes.add(plane2);


// حرکت هواپیما
        TranslateTransition planeMove2 = new TranslateTransition(Duration.seconds(20), plane2);
        planeMove2.setFromX(0);
        planeMove2.setToX(1500);
        planeMove2.setCycleCount(1);
        moves.put(planeMove2, plane2);


        ImageView plane22 = new ImageView(new Image("images/Picsart_25-08-21_16-00-52-271.png"));
        plane22.setFitWidth(50);
        plane22.setFitHeight(40);
        plane22.setLayoutX(-200);
        plane22.setLayoutY(300);
        planes.add(plane22);


// حرکت هواپیما
        TranslateTransition planeMove22 = new TranslateTransition(Duration.seconds(4), plane22);
        planeMove22.setFromX(0);
        planeMove22.setToX(1500);
        planeMove22.setCycleCount(1);
        moves.put(planeMove22, plane22);


        ImageView plane3 = new ImageView(new Image("images/Picsart_25-08-21_16-26-14-335.png"));
        plane3.setRotate(90);
        plane3.setFitWidth(60);
        plane3.setFitHeight(50);
        plane3.setLayoutX(-200);
        plane3.setLayoutY(450);
        planes.add(plane3);


// حرکت هواپیما
        TranslateTransition planeMove3 = new TranslateTransition(Duration.seconds(20), plane3);
        planeMove3.setFromX(0);
        planeMove3.setToX(1500);
        planeMove3.setCycleCount(1);
        moves.put(planeMove3, plane3);


        ImageView plane32 = new ImageView(new Image("images/Picsart_25-08-21_16-26-14-335.png"));
        plane32.setRotate(90);
        plane32.setFitWidth(80);
        plane32.setFitHeight(70);
        plane32.setLayoutX(-200);
        plane32.setLayoutY(450);
        planes.add(plane32);


// حرکت هواپیما
        TranslateTransition planeMove32 = new TranslateTransition(Duration.seconds(20), plane32);
        planeMove32.setFromX(0);
        planeMove32.setToX(1500);
        planeMove32.setCycleCount(1);
        moves.put(planeMove32, plane32);


        ImageView plane4 = new ImageView(new Image("images/Picsart_25-08-21_16-00-52-271.png"));
        plane4.setFitWidth(50);
        plane4.setFitHeight(40);
        plane4.setLayoutX(-200);
        plane4.setLayoutY(550);
        planes.add(plane4);


// حرکت هواپیما
        TranslateTransition planeMove4 = new TranslateTransition(Duration.seconds(20), plane4);
        planeMove4.setFromX(0);
        planeMove4.setToX(1500);
        planeMove4.setCycleCount(1);
        moves.put(planeMove4, plane4);


        ImageView plane5 = new ImageView(new Image("images/Picsart_25-08-21_16-00-52-271.png"));
        plane5.setFitWidth(50);
        plane5.setFitHeight(40);
        plane5.setLayoutX(-200);
        plane5.setLayoutY(650);
        planes.add(plane5);


// حرکت هواپیما
        TranslateTransition planeMove5 = new TranslateTransition(Duration.seconds(20), plane5);
        planeMove5.setFromX(0);
        planeMove5.setToX(1500);
        planeMove5.setCycleCount(1);
        moves.put(planeMove5, plane5);


        //-------------------------------------------
        Media explosionSound2 = new Media(Paths.get("audios/big_explosion_sfx_2.mp3").toUri().toString());
        MediaPlayer explosionSoundPlayer2 = AudioManager.getInstance().register(new MediaPlayer(explosionSound2));


        PauseTransition delay4 = new PauseTransition(Duration.seconds(28));
        delay4.setOnFinished(e -> {
            planeMove32.play();

            AnimationTimer checker = new AnimationTimer() {
                @Override
                public void handle(long now) {
                    // چون حرکت با TranslateTransition هست
                    double x = plane32.getLayoutX() + plane32.getTranslateX();
                    double y = plane32.getLayoutY() + plane32.getTranslateY();

                    // مثلا وقتی رسید به x=650 و y=450
                    if (x >= 650 && Math.abs(y - 450) < 5) {

                        ImageView explosion = new ImageView(new Image("images/firepng.parspng.com-6-300x300.png"));
                        explosion.setFitWidth(50);
                        explosion.setFitHeight(50);
                        explosion.setLayoutX(660);
                        explosion.setLayoutY(460);
                        root.getChildren().add(explosion);
                        explosionSoundPlayer2.play();
                        PauseTransition pause2 = new PauseTransition(Duration.seconds(1.0));
                        pause2.setOnFinished(ev -> {
                            root.getChildren().remove(explosion);
                        });
                        mainApp.getGameManager().register(pause2);
                        pause2.play();
                        removeRocket = missileStartPositions.get(4);

                        PauseTransition pause3 = new PauseTransition(Duration.seconds(1.5));
                        pause3.setOnFinished(ev -> {
                            ImageView explosion2 = new ImageView(new Image("images/towerDefense_tile136.png"));
                            explosion2.setFitWidth(50);
                            explosion2.setFitHeight(50);
                            explosion2.setLayoutX(660);
                            explosion2.setLayoutY(460);
                            root.getChildren().add(explosion2);
                        });
                        mainApp.getGameManager().register(pause3);
                        pause3.play();


                        this.stop(); // فقط یکبار اجرا بشه
                    }
                }
            };
            mainApp.getGameManager().register(checker);
            checker.start();

        });
        mainApp.getGameManager().register(delay4);

        delay4.play();


        PauseTransition delay10 = new PauseTransition(Duration.seconds(50));
        delay10.setOnFinished(e -> planeMove22.play());
        mainApp.getGameManager().register(delay10);
        delay10.play();

        PauseTransition delay6 = new PauseTransition(Duration.seconds(98));
        delay6.setOnFinished(e -> planeMove3.play());
        mainApp.getGameManager().register(delay6);
        delay6.play();

        Media AirRaidSirenSound = new Media(Paths.get("audios/Air Raid Siren with battlefield sound in the background.mp3").toUri().toString());
        MediaPlayer AirRaidSirenSoundPlayer = AudioManager.getInstance().register(new MediaPlayer(AirRaidSirenSound));

        Media planeSound = new Media(Paths.get("audios/in-the-F-14-Tomcat.mp3").toUri().toString());
        planeSoundPlayer = (AudioManager.getInstance().register(new MediaPlayer(planeSound)));


        PauseTransition delay = new PauseTransition(Duration.seconds(19));
        delay.setOnFinished(e -> AirRaidSirenSoundPlayer.play());
        mainApp.getGameManager().register(delay);
        delay.play();

//        PauseTransition delay9 = new PauseTransition(Duration.seconds(79));
//        delay9.setOnFinished(e -> AirRaidSirenSoundPlayer.play());
//        delay9.play();

// ۵6 ثانیه تأخیر قبل از شروع حرکت
        PauseTransition delay2 = new PauseTransition(Duration.seconds(29));
        delay2.setOnFinished(e -> {
            planeMove32.play();

        });
        mainApp.getGameManager().register(delay2);
        delay2.play();

        PauseTransition delay5 = new PauseTransition(Duration.seconds(99));
        delay5.setOnFinished(e -> {
            planeMove.play();
            planeMove2.play();
            planeMove4.play();
            planeMove5.play();
        });
        mainApp.getGameManager().register(delay5);
        delay5.play();

        PauseTransition delay8 = new PauseTransition(Duration.seconds(99));
        delay8.setOnFinished(e -> planeSoundPlayer.play());
        mainApp.getGameManager().register(delay8);
        delay8.play();

        PauseTransition delay3 = new PauseTransition(Duration.seconds(29));
        delay3.setOnFinished(e -> planeSoundPlayer.play());
        mainApp.getGameManager().register(delay3);
        delay3.play();

        root.getChildren().addAll(planes);

        for (Map.Entry<TranslateTransition, ImageView> move : moves.entrySet()) {
            move.getKey().setOnFinished(e -> {
                if (root.getChildren().contains(move.getValue())) {
                    health.set(health.get() - 1);
                    root.getChildren().remove(move.getValue());
                    if (health.get() <= (int) (allEnem * 0.8) && !gameOverShown) {
                        gameOverShown = true;
                        GameOver gameOver = new GameOver(mainApp);
                        gameOver.show(stage);

                    }
                }
            });
        }

        // مختصات اولیه موشک

        double missileStartX = 1255;
        double missileStartY = 203;


// ساخت چند موشک
        for (int i = 0; i < missileStartPositions.size(); i++) {
            if (!missileStartPositions.get(i).equals(removeRocket)) {
                Image missileImg = new Image("images/towerDefense_tile251.png");
                ImageView missile = new ImageView(missileImg);
                missile.setRotate(270);
                missile.setFitWidth(50);
                missile.setFitHeight(50);

                Point2D startPos = missileStartPositions.get(i);
                missile.setLayoutX(startPos.getX());
                missile.setLayoutY(startPos.getY());


                // ذخیره موقعیت اولیه در UserData
//            missile.setUserData(new Point2D(missileStartX, currentMissileStartY));

//            int index = i;
                // انتخاب موشک با کلیک
                missile.setOnMouseClicked(e -> {
                    selectedMissile = missile;
                    System.out.println("موشک شماره " + (missiles.indexOf(missile) + 1) + " انتخاب شد!");

                    missiles.forEach(m -> m.setStyle(""));
                    missile.setStyle("-fx-effect: dropshadow(gaussian, lime, 20, 0.5, 0, 0);");

//                pane.requestFocus();
                });

                missiles.add(missile);
                root.getChildren().add(missile);
            }

//            missile.toFront();
        }
//        selectedMissile.set(missiles.get(0));


//        TranslateTransition missileMove = new TranslateTransition(Duration.seconds(3), selectedMissile.get());
//        missileMove.setFromX(0);
//        missileMove.setToX(-1300);
//
//        // چک کردن برخورد
//        AnimationTimer collisionCheck = new AnimationTimer() {
//            @Override
//            public void handle(long now) {
//
//                ImageView missile = selectedMissile.get();
//
//                if (missile == null) {
//                    return; // هیچ موشکی انتخاب نشده، چیزی چک نکن
//                }
//
//                if (plane.getBoundsInParent().intersects(selectedMissile.get().getBoundsInParent())) {
//                    System.out.println("برخورد شد!");
//                    Pane parent = (Pane) plane.getParent();
//                    if (parent != null) {
//                        root.getChildren().remove(plane);
//                    }
//
//                    // موشک ریست میشه
//                    missileMove.stop();
//                    selectedMissile.get().setLayoutX(missileStartX);
//                    selectedMissile.get().setLayoutY(missileStartY);
//                    selectedMissile.get().setTranslateX(0);
//                    selectedMissile.get().setTranslateY(0);
//                    stop();
//                }
//            }
//        };
//
//        missileMove.setOnFinished(ev -> {
//            // وقتی مسیر تموم شد → موشک برگرده سرجای اول
//            selectedMissile.get().setTranslateX(0);
//            selectedMissile.get().setTranslateY(0);
//            selectedMissile.get().setLayoutX(missileStartX);
//            selectedMissile.get().setLayoutY(missileStartY);
//            collisionCheck.stop();
//        });
//
//        collisionCheck.start();

        // حرکت موشک به سمت بالا
//        TranslateTransition missileMove = new TranslateTransition(Duration.seconds(3), missile);
//        missileMove.setFromX(0);
//        missileMove.setToX(-1250);
//        missileMove.setCycleCount(1);

        // وقتی حرکت موشک تموم شد (به هر دلیلی)
//        missileMove.setOnFinished(ev -> {
//            missile.setLayoutX(missileStartX);
//            missile.setLayoutY(missileStartY);
//            missile.setTranslateX(0);
//            missile.setTranslateY(0);
//        });


        // اضافه کردن به صفحه


        // چک کردن برخورد
        // چک کردن برخورد
//        AnimationTimer collisionCheck = new AnimationTimer() {
//            @Override
//            public void handle(long now) {
//                ImageView missile = selectedMissile.get();
//                if (missile != null && plane.getBoundsInParent().intersects(missile.getBoundsInParent())) {
//                    pane.getChildren().remove(plane);
//
//                    // همون لحظه موشک ریست شه
//                    missile.setTranslateX(0);
//                    missile.setTranslateY(0);
//                    missile.setLayoutX(missileStartX);
//                    missile.setLayoutY(missileStartY + (missiles.indexOf(missile) * 60));
//                }
//            }
//        };
//        collisionCheck.start();

        // --- پنل سمت راست (تایمر و سطح) ---
        Label timeTitle = new Label("Elapsed time:");
        timeTitle.getStyleClass().add("time_label");
        Label timerLabel = new Label("03:00");
        timerLabel.getStyleClass().add("time_label2");
        timeTitle.setTranslateX(5);
        timerLabel.setTranslateX(5);

        Label levelTitle = new Label("Game level:");
        levelTitle.getStyleClass().add("time_label");
        Label levelValue = new Label(gameLevel);
        levelValue.getStyleClass().add("time_label");
        levelTitle.setTranslateX(5);
        levelValue.setTranslateX(5);

        Label assetTitle = new Label();
        assetTitle.textProperty().bind(asset.asString("Asset: %d"));
        assetTitle.getStyleClass().add("time_label");
        assetTitle.setTranslateX(5);
        assetTitle.setTranslateX(5);
        //1.
        ImageView defensiveTower1 = new ImageView(new Image("Images/towerDefense_tile249.png"));
        defensiveTower1.setFitWidth(40);
        defensiveTower1.setFitHeight(40);
        Label defensiveTowerCost1 = new Label("==> 1 $");
        defensiveTowerCost1.setStyle("-fx-text-fill:white; -fx-font-size:30px;");
        defensiveTower1.setTranslateX(5);
        defensiveTowerCost1.setTranslateX(5);
        HBox fordtc1 = new HBox(5);
        fordtc1.getChildren().addAll(defensiveTower1, defensiveTowerCost1);
        //2.
        ImageView defensiveTower2 = new ImageView(new Image("Images/towerDefense_tile203.png"));
        defensiveTower2.setFitWidth(40);
        defensiveTower2.setFitHeight(40);
        Label defensiveTowerCost2 = new Label("==> 2 $");
        defensiveTowerCost2.setStyle("-fx-text-fill:white; -fx-font-size:30px;");
        defensiveTower2.setTranslateX(5);
        defensiveTowerCost2.setTranslateX(5);
        HBox fordtc2 = new HBox(5);
        fordtc2.getChildren().addAll(defensiveTower2, defensiveTowerCost2);
        //3.
        ImageView defensiveTower3 = new ImageView(new Image("Images/towerDefense_tile250.png"));
        defensiveTower3.setFitWidth(40);
        defensiveTower3.setFitHeight(40);
        Label defensiveTowerCost3 = new Label("==> 3 $");
        defensiveTowerCost3.setStyle("-fx-text-fill:white; -fx-font-size:30px;");
        defensiveTower3.setTranslateX(5);
        defensiveTowerCost3.setTranslateX(5);
        HBox fordtc3 = new HBox(5);
        fordtc3.getChildren().addAll(defensiveTower3, defensiveTowerCost3);
        //4.
        ImageView defensiveTower4 = new ImageView(new Image("Images/towerDefense_tile204.png"));
        defensiveTower4.setFitWidth(40);
        defensiveTower4.setFitHeight(40);
        Label defensiveTowerCost4 = new Label("==> 4 $");
        defensiveTowerCost4.setStyle("-fx-text-fill:white; -fx-font-size:30px;");
        defensiveTower4.setTranslateX(5);
        defensiveTowerCost4.setTranslateX(5);
        HBox fordtc4 = new HBox(5);
        fordtc4.getChildren().addAll(defensiveTower4, defensiveTowerCost4);
        //5.
        ImageView defensiveTower5 = new ImageView(new Image("Images/towerDefense_tile206.png"));
        defensiveTower5.setFitWidth(40);
        defensiveTower5.setFitHeight(40);
        Label defensiveTowerCost5 = new Label("==> 5 $");
        defensiveTowerCost5.setStyle("-fx-text-fill:white; -fx-font-size:30px;");
        defensiveTower5.setTranslateX(5);
        defensiveTowerCost5.setTranslateX(5);
        HBox fordtc5 = new HBox(5);
        fordtc5.getChildren().addAll(defensiveTower5, defensiveTowerCost5);
        //6.
        ImageView defensiveTower6 = new ImageView(new Image("Images/towerDefense_tile205.png"));
        defensiveTower6.setFitWidth(40);
        defensiveTower6.setFitHeight(40);
        Label defensiveTowerCost6 = new Label("==> 6 $");
        defensiveTowerCost6.setStyle("-fx-text-fill:white; -fx-font-size:30px;");
        defensiveTower6.setTranslateX(5);
        defensiveTowerCost6.setTranslateX(5);
        HBox fordtc6 = new HBox(5);
        fordtc6.getChildren().addAll(defensiveTower6, defensiveTowerCost6);

        Label healthTitle = new Label();
        healthTitle.textProperty().bind(health.asString("Health: %d / " + finalAllEnemies));
        healthTitle.getStyleClass().add("time_label");
        healthTitle.setTranslateX(5);
        healthTitle.setTranslateX(5);

        Button zoomInBtn = new Button("+");
        Button zoomOutBtn = new Button("-");
        zoomInBtn.setPrefSize(40, 40);
        zoomOutBtn.setPrefSize(40, 40);
        zoomInBtn.setStyle("-fx-text-fill: #16BD00; -fx-background-color: #000000;-fx-font-weight: bold;");
        zoomOutBtn.setStyle("-fx-text-fill: #16BD00; -fx-background-color: #000000;-fx-font-weight: bold;");
        HBox zoom = new HBox(5);
        zoom.getChildren().addAll(zoomOutBtn, zoomInBtn);
        zoom.setAlignment(Pos.BOTTOM_CENTER);
        zoom.setPrefHeight(320);

        VBox vbox = new VBox(10);
        vbox.getChildren().addAll(timeTitle, timerLabel, levelTitle, levelValue, assetTitle, fordtc1, fordtc2, fordtc3, fordtc4, fordtc5, fordtc6, healthTitle, zoom);
        vbox.getStyleClass().add("root2");
        vbox.setPrefWidth(500);

        Label label = new Label("coins");
        label.setStyle("-fx-font-weight: bold; -fx-text-fill: #2ecc71; -fx-font-size:25px;");

        ProgressBar progressBar = new ProgressBar();
        progressBar.setPrefWidth(1300);
        progressBar.setPrefHeight(30);

// ✅ بایند کردن ProgressBar به currentCoins
        progressBar.progressProperty().bind(
                currentCoins.divide((double) maxCoins)
        );

// استایل ProgressBar
        progressBar.setStyle(
                "-fx-accent: #2ecc71;" +   // رنگ سبز پرشده
                        "-fx-control-inner-background: #f7e6c5;" // رنگ پس‌زمینه (قسمت خالی)
        );

        HBox hbox = new HBox(10, label, progressBar);

        VBox leftSide = new VBox();
        leftSide.getChildren().addAll(grid, hbox);

        HBox gameRoot = new HBox();
        gameRoot.getChildren().addAll(leftSide, vbox);

        StackPane spp = new StackPane();
        root.setPickOnBounds(false);
        pane.setPickOnBounds(false);

//        pane.setMouseTransparent(false);
//        gameRoot.setMouseTransparent(false);

        spp.getChildren().addAll(gameRoot, pane, root);


        Scene gameScene = new Scene(spp, 1600, 1200);
        gameScene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        //************************************************
//// بزرگنمایی
//        zoomInBtn.setOnAction(e -> {
//            zoomFactor *= 1.1;
//            applyZoom(spp);
//            spp.requestFocus();
//        });
//
//// کوچکنمایی
//        zoomOutBtn.setOnAction(e -> {
//            zoomFactor /= 1.1;
//            applyZoom(spp);
//            spp.requestFocus();
//        });
//
////        double zoomFactor = 1.0;
////        double mouseX;
////        double mouseY;
//
//        // --- برای Drag موس (حرکت دوربین) ---
//        gameScene.setOnMousePressed(e -> {
//            mouseX = e.getSceneX();
//            mouseY = e.getSceneY();
//        });
//
//        gameScene.setOnMouseDragged(e -> {
//            double dx = e.getSceneX() - mouseX;
//            double dy = e.getSceneY() - mouseY;
//
//            spp.setTranslateX(spp.getTranslateX() + dx);
//            spp.setTranslateY(spp.getTranslateY() + dy);
//
//            mouseX = e.getSceneX();
//            mouseY = e.getSceneY();
//        });
        //************************************************
// تابع مشترک برای اعمال بزرگنمایی


//        Rectangle clip = new Rectangle(1600, 1200);
//        spp.setClip(clip);
//
//
//        gameScene.setOnScroll(e -> {
//            if (e.getDeltaY() > 0) {
//                zoomFactor *= 1.1; // بزرگنمایی
//            } else {
//                zoomFactor /= 1.1; // کوچکنمایی
//            }
//
//            // --- محدودیت ---
//            double minScale = 1.0;   // از اندازه اولیه کوچیک‌تر نشه
//            double maxScale = 5.0;   // دلخواه: نهایت بزرگنمایی
//
//            if (zoomFactor < minScale) zoomFactor = minScale;
//            if (zoomFactor > maxScale) zoomFactor = maxScale;
//
//            spp.setScaleX(zoomFactor);
//            spp.setScaleY(zoomFactor);
//        });
//
//
//        gameScene.setOnMousePressed(e -> {
//            mouseX = e.getSceneX();
//            mouseY = e.getSceneY();
//        });
//
//        gameScene.setOnMouseDragged(e -> {
//            double dx = e.getSceneX() - mouseX;
//            double dy = e.getSceneY() - mouseY;
//
//            spp.setTranslateX(spp.getTranslateX() + dx);
//            spp.setTranslateY(spp.getTranslateY() + dy);
//
//            mouseX = e.getSceneX();
//            mouseY = e.getSceneY();
//        });

//        gameScene.setOnKeyPressed(e -> {
//            System.out.println("Key pressed: " + e.getCode());
//        });


//        grid.setOnKeyPressed(e -> {
//            if (e.getCode() == KeyCode.ENTER && selectedTower != null) {
//                shootFromTower(selectedTower, pane);
//                System.out.println("enter");
//            }
//        });

        //***************************
        gameScene.setOnKeyPressed(event -> {
            if (selectedTower != null && event.getCode() == KeyCode.SPACE) {
                shoot(selectedTower,pane);
                System.out.println("شلیییکککککک");
            }
        });


        //***************************


        spp.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.SPACE) {

                if (selectedMissile != null) {
                    shootMissile(root, selectedMissile);
//                    missileInMotion = true;
                } else {
                    System.out.println("هیچ موشکی انتخاب نشده!");
                }
            }

        });

        spp.requestFocus();

        // تایمر ثانیه‌شمار
        int totalSeconds = 3 * 60; // 5 دقیقه = 300 ثانیه
        IntegerProperty timeLeft = new SimpleIntegerProperty(totalSeconds);

        Timeline[] countdown = new Timeline[1]; // آرایه یک‌خونه‌ای برای نگه داشتن رفرنس

        countdown[0] = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> {
                    timeLeft.set(timeLeft.get() - 1);

                    // آپدیت متن تایمر
                    int minutes = timeLeft.get() / 60;
                    int seconds = timeLeft.get() % 60;
                    timerLabel.setText(String.format("%02d:%02d", minutes, seconds));

                    // وقتی زمان تموم شد
                    if (timeLeft.get() <= 0 && !gameOverShown) {
                        countdown[0].stop();
                        System.out.println("🎉 تبریک! شما برنده شدید!");
                        WinGame winGame = new WinGame(mainApp);
                        winGame.show(stage);
                    }
                })
        );

        countdown[0].setCycleCount(totalSeconds);
        countdown[0].play();

        stage.setScene(gameScene);
    }

    private void applyZoom(StackPane spp) {
        double minScale = 1.0;
        double maxScale = 5.0;

        if (zoomFactor < minScale) zoomFactor = minScale;
        if (zoomFactor > maxScale) zoomFactor = maxScale;

        spp.setScaleX(zoomFactor);
        spp.setScaleY(zoomFactor);
    }

    private void shoot(ImageView tower,Pane pane) {
        double towerX = tower.getLayoutX() + tower.getFitWidth() / 2;
        double towerY = tower.getLayoutY() + tower.getFitHeight() / 2;
        double angle = Math.toRadians(tower.getRotate());
        double distance = TILE_SIZE; // فاصله تیر جلوتر از برج

        // مختصات تیر در Pane
        double shotX = towerX + Math.cos(angle) * distance;
        double shotY = towerY + Math.sin(angle) * distance;

        // بررسی سربازان
        for (Node node : pane.getChildren()) {
            if (node instanceof ImageView soldier && "enemy".equals(soldier.getUserData())) {

                // مختصات سرباز در همان Coordinate Space (Pane)
                Bounds soldierBounds = soldier.getBoundsInParent();

                if (soldierBounds.contains(shotX, shotY)) {
                    // سرباز کشته شد
                    pane.getChildren().remove(soldier);

                    asset.set(asset.get() + 1);
                    currentCoins.set(currentCoins.get() + 1);

                    System.out.println("سرباز توسط برج کشته شد!");
                    break; // فقط یک سرباز در مسیر تیر
                }
            }
        }
    }


    private void shootMissile(Pane root, ImageView missile) {
//        if (missileInMotion) {
//            System.out.println("یک موشک در حال حرکت است، لطفا صبر کنید!");
//            return;
//        }

//        missileInMotion = true;

        Media rocketSound = new Media(Paths.get("audios/missile launch sound.mp3").toUri().toString());
        MediaPlayer rocketSoundPlayer = AudioManager.getInstance().register(new MediaPlayer(rocketSound));
        rocketSoundPlayer.play();

        // پیدا کردن موقعیت اولیه این موشک خاص
        int missileIndex = missiles.indexOf(missile);
        Point2D startPosition = missileStartPositions.get(missileIndex);
        double startX = startPosition.getX();
        double startY = startPosition.getY();

        // حرکت موشک
        TranslateTransition missileMove = new TranslateTransition(Duration.seconds(3), missile);
        missileMove.setFromX(0);
        missileMove.setToX(-1300);

        Media explosionSound = new Media(Paths.get("audios/big_explosion_sfx_2.mp3").toUri().toString());
        MediaPlayer explosionSoundPlayer = AudioManager.getInstance().register(new MediaPlayer(explosionSound));

        // چک برخورد
        AnimationTimer collisionCheck = new AnimationTimer() {
            private boolean planeDestroyed = false;

            @Override
            public void handle(long now) {
                for (int i = 0; i < planes.size(); i++) {
                    ImageView plane = planes.get(i);

                    // اگر هواپیما قبلاً نابود شده، چیزی چک نکن
                    if (planeDestroyed) {
                        return;
                    }

                    // اگر هواپیما وجود نداره (ممکنه از جای دیگه حذف شده باشه)
                    if (!root.getChildren().contains(plane)) {
//                        planeDestroyed = true;
//                        this.stop();
//                        return;
                        continue;
                    }

                    if (missile.getBoundsInParent().intersects(plane.getBoundsInParent())) {
                        explosionSoundPlayer.play();
                        if (planeSoundPlayer != null) {
                            planeSoundPlayer.pause();
                        }

                        System.out.println("برخورد!");
                        planeDestroyed = true;
                        asset.set(asset.get() + 5);
                        currentCoins.set(currentCoins.get() + 5);
                        // حذف هواپیما
                        root.getChildren().remove(plane);
                        missileMove.stop();

                        // متوقف کردن collision check
                        this.stop();

                        // ریست کردن موشک
                        resetMissile(missile, startX, startY);
                    }
                }
            }
        };


        missileMove.setOnFinished(ev -> {
            collisionCheck.stop();
            resetMissile(missile, startX, startY);
        });

        missileMove.play();
        mainApp.getGameManager().register(collisionCheck);
        collisionCheck.start();
    }

    private void resetMissile(ImageView missile, double startX, double startY) {
        missile.setTranslateX(0);
        missile.setTranslateY(0);
        missile.setLayoutX(startX);
        missile.setLayoutY(startY);

//        missileInMotion = false;
    }

    // -----------------------
    //  متدهای کمکی ساخت کاشی
    // -----------------------
    private StackPane createBaseTile(String type) {
        Image img = new Image(type + ".png");
        ImageView baseImg = new ImageView(img);
        baseImg.setFitWidth(TILE_SIZE);
        baseImg.setFitHeight(TILE_SIZE);
        return new StackPane(baseImg);
    }

//    private void shootMissile(Pane pane, ImageView missile, ImageView plane) {
//
//    }


//    private void addWarButton(StackPane tileStack) {
//        javafx.scene.control.Button startWar = new javafx.scene.control.Button("WAR");
//        tileStack.getChildren().add(startWar);
//        startWar.setStyle("-fx-background-color: #000000; -fx-text-fill: #FFA500;");
//        Media sound = new Media(Paths.get("audios/Dramatic Horn Sound Effect.mp3").toUri().toString());
//        MediaPlayer mediaPlayer = new MediaPlayer(sound);
//        Media sound2 = new Media(Paths.get("audios/war effect.mp3").toUri().toString());
//        MediaPlayer mediaPlayer2 = new MediaPlayer(sound2);
//        Media sound3 = new Media(Paths.get("audios/war.mp3").toUri().toString());
//        MediaPlayer mediaPlayer3 = new MediaPlayer(sound3);
//        mediaPlayer3.setVolume(0.1);
//
//        startWar.setOnAction(e -> {
//            mediaPlayer.play();
//            tileStack.getChildren().remove(startWar);
//        });
//
//        mediaPlayer.setOnEndOfMedia(() -> {
//            mediaPlayer2.play();
//            mediaPlayer3.play();
//        });
//    }


    private void addMine(StackPane tileStack) {
        ImageView mineImg = new ImageView(new Image("images/towerDefense_tile272.png"));
        mineImg.setFitWidth(TILE_SIZE);
        mineImg.setFitHeight(TILE_SIZE);
        mineImg.setUserData("active"); // مین فعال

        tileStack.getChildren().add(mineImg);
        minesImage.add(mineImg);
    }

    private void addSpeed(StackPane tileStack) {
        ImageView speedImg = new ImageView(new Image("images/towerDefense_tile113.png"));
        speedImg.setFitWidth(25);
        speedImg.setFitHeight(25);
        speedImg.setUserData("active"); // مین فعال

        tileStack.getChildren().add(speedImg);
        speedImage.add(speedImg);
    }

    private void addPTrees2(StackPane tileStack) {
        ImageView imgv = new ImageView(new Image("images/towerDefense_tile132.png"));
        imgv.setFitWidth(TILE_SIZE);
        imgv.setFitHeight(TILE_SIZE);
        tileStack.getChildren().add(imgv);
    }

    private void addPadafand(StackPane tileStack, boolean type2) {
        ImageView lun2 = new ImageView(new Image("images/towerDefense_tile182.png"));
        lun2.setFitWidth(TILE_SIZE);
        lun2.setFitHeight(TILE_SIZE);
        ImageView imgv = new ImageView(new Image(type2 ? "images/towerDefense_tile206.png" : "images/towerDefense_tile205.png"));
        imgv.setFitWidth(TILE_SIZE);
        imgv.setFitHeight(TILE_SIZE);
        imgv.setRotate(270);
        tileStack.getChildren().addAll(lun2, imgv);
    }

    private void addPTrees(StackPane tileStack) {
        ImageView imgv = new ImageView(new Image("images/towerDefense_tile134.png"));
        imgv.setFitWidth(TILE_SIZE);
        imgv.setFitHeight(TILE_SIZE);
        tileStack.getChildren().add(imgv);
    }

    private void addSpecial(StackPane tileStack) {
        ImageView imgv = new ImageView(new Image("images/towerDefense_tile131.png"));
        imgv.setFitWidth(TILE_SIZE);
        imgv.setFitHeight(TILE_SIZE);
        tileStack.getChildren().add(imgv);
    }

    private void addPointsTree(StackPane tileStack) {
        ImageView trees = new ImageView(new Image("images/towerDefense_tile130.png"));
        trees.setFitWidth(TILE_SIZE);
        trees.setFitHeight(TILE_SIZE);
        tileStack.getChildren().add(trees);
    }

    // -----------------------
    //  متد ساخت کاشی قابل ساخت (buildable)
    // -----------------------
    private void addBuildableTile(StackPane tileStack, Point
            currentPoint, Set<Point> points, Set<Point> points2) {
        // یک finalTowerImg مخصوص این کاشی
        ImageView finalTowerImg = new ImageView();
        finalTowerImg.setFitWidth(TILE_SIZE);
        finalTowerImg.setFitHeight(TILE_SIZE);
        finalTowerImg.setVisible(false);

        ImageView buildIcon = new ImageView(new Image("images/towerDefense_tile112.png"));
        buildIcon.setFitWidth(TILE_SIZE);
        buildIcon.setFitHeight(TILE_SIZE);
        buildIcon.setCursor(Cursor.HAND);

        if (points.contains(currentPoint)) {
            buildIcon.setImage(new Image("images/towerDefense_tile039.png"));

        }

        if (points2.contains(currentPoint)) {
            buildIcon.setImage(new Image("images/towerDefense_tile062.png"));

        }


        // تصاویر کوچک برای منو
        Image[] icons = new Image[]{
                new Image("images/towerDefense_tile203.png"),
                new Image("images/towerDefense_tile204.png"),
                new Image("images/towerDefense_tile249.png"),
                new Image("images/towerDefense_tile250.png")
        };

        ContextMenu towerMenu = new ContextMenu();
        for (int i = 0; i < icons.length; i++) {
            ImageView thumb = new ImageView(icons[i]);
            thumb.setFitWidth(30);
            thumb.setFitHeight(30);
            CustomMenuItem item = new CustomMenuItem(thumb, true); // allow hiding on click
            final int index = i;
            item.setOnAction(e -> {
                // وقتی مدل انتخاب شد، منوی جهت نمایش داده می‌شود
                finalTowerImg.setImage(icons[index]);
                ContextMenu directionMenu = createDirectionMenu(finalTowerImg, tileStack, buildIcon);
                directionMenu.show(buildIcon, Side.RIGHT, 0, 0);
            });
            towerMenu.getItems().add(item);
        }

        buildIcon.setOnMouseClicked(e -> {
            // راست کلیک یا چپ کلیک هردو می‌تونه منو رو باز کنه (اگر خواستی فقط راست کلیک بذار)
            if (e.getButton() == MouseButton.PRIMARY || e.getButton() == MouseButton.SECONDARY) {
                towerMenu.show(buildIcon, Side.RIGHT, 0, 0);
            }
        });

        ImageView lun = new ImageView(new Image("images/towerDefense_tile180.png"));
        lun.setFitWidth(TILE_SIZE);
        lun.setFitHeight(TILE_SIZE);

//        finalTowerImg.setUserData("tower");

        // اضافه کردن به tile
        tileStack.getChildren().addAll(buildIcon, finalTowerImg);
    }

    private ContextMenu createDirectionMenu(ImageView finalTowerImg, StackPane tileStack, ImageView
            buildIcon) {
        ContextMenu directionMenu = new ContextMenu();

        javafx.scene.control.MenuItem up = new javafx.scene.control.MenuItem("up");
        javafx.scene.control.MenuItem down = new javafx.scene.control.MenuItem("down");
        javafx.scene.control.MenuItem left = new javafx.scene.control.MenuItem("left");
        javafx.scene.control.MenuItem right = new javafx.scene.control.MenuItem("right");

        up.setOnAction(ev -> placeTowerWithDirection(finalTowerImg, tileStack, buildIcon, 0));
        down.setOnAction(ev -> placeTowerWithDirection(finalTowerImg, tileStack, buildIcon, 180));
        left.setOnAction(ev -> placeTowerWithDirection(finalTowerImg, tileStack, buildIcon, 270));
        right.setOnAction(ev -> placeTowerWithDirection(finalTowerImg, tileStack, buildIcon, 90));

        directionMenu.getItems().addAll(up, down, left, right);
        return directionMenu;
    }

    private void placeTowerWithDirection(ImageView finalTowerImg, StackPane tileStack, ImageView buildIcon,
                                         double angle) {
        Image img = finalTowerImg.getImage();
        if (img.getUrl().contains("images/towerDefense_tile249.png") && asset.get() >= 1) {
            asset.set(asset.get() - 1);
            currentCoins.set(currentCoins.get() - 1);
            tekrar(finalTowerImg, tileStack, buildIcon, angle);
        } else if (img.getUrl().contains("images/towerDefense_tile203.png") && asset.get() >= 2) {
            asset.set(asset.get() - 2);
            currentCoins.set(currentCoins.get() - 2);

            tekrar(finalTowerImg, tileStack, buildIcon, angle);
            ;
        } else if (img.getUrl().contains("images/towerDefense_tile250.png") && asset.get() >= 3) {
            asset.set(asset.get() - 3);
            currentCoins.set(currentCoins.get() - 3);

            tekrar(finalTowerImg, tileStack, buildIcon, angle);
        } else if (img.getUrl().contains("images/towerDefense_tile204.png") && asset.get() >= 4) {
            asset.set(asset.get() - 4);
            currentCoins.set(currentCoins.get() - 4);

            tekrar(finalTowerImg, tileStack, buildIcon, angle);
        } else if (img.getUrl().contains("images/towerDefense_tile206.png") && asset.get() >= 5) {
            asset.set(asset.get() - 5);
            currentCoins.set(currentCoins.get() - 5);

            tekrar(finalTowerImg, tileStack, buildIcon, angle);
        } else if (img.getUrl().contains("images/towerDefense_tile205.png") && asset.get() >= 6) {
            asset.set(asset.get() - 6);
            currentCoins.set(currentCoins.get() - 6);

            tekrar(finalTowerImg, tileStack, buildIcon, angle);
        }
    }

    private void tekrar(ImageView finalTowerImg, StackPane tileStack, ImageView buildIcon, double angle) {
        finalTowerImg.setRotate(angle);
        finalTowerImg.setVisible(true);
        tileStack.getChildren().remove(buildIcon); // برداشتن آیکون ساخت
        ImageView lun = new ImageView(new Image("images/towerDefense_tile180.png"));
        lun.setFitWidth(TILE_SIZE);
        lun.setFitHeight(TILE_SIZE);
        tileStack.getChildren().add(tileStack.getChildren().indexOf(finalTowerImg), lun);
        finalTowerImg.setOnMouseClicked(e -> {
            selectedTower = finalTowerImg;
            System.out.println("برج انتخاب شد!");
        });

    }


    //**************************************************************************************
//        finalTowerImg.setOnMouseClicked(e -> {
//            selectedTower = finalTowerImg;
//            selectedTower.setRotate(angle);
//            selectedTower.setVisible(true);// این برج انتخاب بشه
//            System.out.println("برج انتخاب شد!");
//        });
//    }
//****************&&&&&&&&&&&&&&&&&&&&&&
//    private void shootFromTower(ImageView tower, Pane pane) {
//        // موقعیت برج نسبت به صحنه
//        Point2D towerPos = tower.localToScene(tower.getFitWidth() / 2, tower.getFitHeight() / 2);
//        double towerX = towerPos.getX();
//        double towerY = towerPos.getY();
//
//        // شعاع برد برج (مثلا 3 کاشی)
//        double range = TILE_SIZE * 3;
//        double tolerance = TILE_SIZE / 2.0; // پهنای خط دید
//
//        Iterator<Node> it = pane.getChildren().iterator();
//        while (it.hasNext()) {
//            Node node = it.next();
//
//            if (!(node instanceof ImageView)) continue;
//            ImageView soldier = (ImageView) node;
//            if (!"enemy".equals(soldier.getUserData())) continue;
//
//            // موقعیت سرباز نسبت به صحنه
//            Point2D soldierPos = soldier.localToScene(soldier.getFitWidth() / 2, soldier.getFitHeight() / 2);
//            double soldierX = soldierPos.getX();
//            double soldierY = soldierPos.getY();
//
//            double dx = soldierX - towerX;
//            double dy = soldierY - towerY;
//
//            boolean inLine = false;
//            double angle = tower.getRotate() % 360;
//            if (angle < 0) angle += 360;
//
//            // بررسی راستای سرباز نسبت به برج
//            if (angle == 0) {         // بالا
//                inLine = (Math.abs(dx) <= tolerance && dy < 0 && Math.abs(dy) <= range);
//            } else if (angle == 180) { // پایین
//                inLine = (Math.abs(dx) <= tolerance && dy > 0 && dy <= range);
//            } else if (angle == 90) {  // راست
//                inLine = (Math.abs(dy) <= tolerance && dx > 0 && dx <= range);
//            } else if (angle == 270) { // چپ
//                inLine = (Math.abs(dy) <= tolerance && dx < 0 && Math.abs(dx) <= range);
//            }
//
//            if (inLine) {
//                it.remove(); // حذف از لیست
//                pane.getChildren().remove(soldier); // حذف از صحنه
//                System.out.println("💥 سرباز حذف شد توسط برج!");
//            }
//        }
//    }


}
