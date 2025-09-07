import javafx.scene.media.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

public class AudioManager {
    public static final AudioManager instance = new AudioManager();

    public static AudioManager getInstance(){
        return instance;
    }

    private final List<MediaPlayer> players = new ArrayList<>();

    // اضافه کردن یک پلیر به لیست
    public MediaPlayer register(MediaPlayer player) {
        players.add(player);
        return player;
    }

    // قطع همه‌ی صداها
    public void stopAll() {
        for (MediaPlayer player : players) {
            try {
                player.stop();
            } catch (Exception ignored) {}
        }
        players.clear();
    }
}
