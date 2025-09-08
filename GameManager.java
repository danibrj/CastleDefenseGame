import javafx.animation.AnimationTimer;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;

import java.util.ArrayList;
import java.util.List;

public class GameManager {
//    public static final GameManager gins = new GameManager();
//
//    public static GameManager getGins(){
//        return gins;
//    }

    private final List<AnimationTimer> timers = new ArrayList<>();
    private final List<Timeline> timelines = new ArrayList<>();
    private final List<PauseTransition> pauses = new ArrayList<>();

    public void register(AnimationTimer timer) {
        timers.add(timer);
    }

    public void register(Timeline timeline) {
        timelines.add(timeline);
    }

    public void register(PauseTransition pause) {
        pauses.add(pause);
    }

    public void stopAll() {
        for (AnimationTimer t : timers) t.stop();
        for (Timeline tl : timelines) tl.stop();
        for (PauseTransition p : pauses) p.stop();
        timers.clear();
        timelines.clear();
        pauses.clear();
    }
}
