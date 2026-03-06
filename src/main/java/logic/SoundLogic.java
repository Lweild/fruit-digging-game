package logic;

import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.net.URL;
import java.util.HashMap;

/**
 * SoundLogic handles the audio management for the game, including background music (BGM)
 * and sound effects (SFX).
 * <p>
 * It utilizes the Singleton pattern to ensure global access to audio controls and uses
 * a caching mechanism for sound effects to improve performance and reduce latency.
 * </p>
 */
public class SoundLogic {
    /** The single instance of SoundLogic. */
    private static SoundLogic instance;

    /** The media player responsible for playing continuous background music. */
    private MediaPlayer bgm;

    /** Flag to track if the background music is muted. */
    private boolean muteMusic;

    /** Flag to track if sound effects are muted. */
    private boolean muteSfx;

    /** * A cache for {@link AudioClip} objects to avoid reloading the same sound files
     * from disk multiple times.
     */
    private final HashMap<String, AudioClip> soundCache = new HashMap<>();

    /**
     * Default constructor for SoundLogic.
     */
    public SoundLogic(){}

    /**
     * Retrieves the Singleton instance of SoundLogic.
     * @return The active SoundLogic instance.
     */
    public static SoundLogic getInstance(){
        if(instance == null) instance = new SoundLogic();
        return instance;
    }

    /**
     * Plays background music from the specified file located in the "sound/" resource folder.
     * <p>
     * If music is already playing, it is stopped before the new track begins.
     * The music is set to loop indefinitely at a preset volume level.
     * </p>
     * @param filename The name of the audio file (e.g., "title.mp3").
     */
    public void playBGM(String filename){
        try{
            if(bgm != null) bgm.stop();
            URL path = getClass().getClassLoader().getResource("sound/"+ filename);
            if(path != null){
                Media media = new Media(path.toString());
                bgm = new MediaPlayer(media);
                bgm.setCycleCount(MediaPlayer.INDEFINITE);
                bgm.setVolume(0.067);
                bgm.play();
                bgm.setMute(muteMusic);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Plays a short sound effect (SFX) from the specified file.
     * <p>
     * To optimize performance, the sound is loaded into a cache the first time it is played.
     * If SFX is currently muted, this method returns without playing anything.
     * </p>
     * @param filename The name of the sound effect file (e.g., "dig.wav").
     */
    public void playSFX(String filename){
        if(muteSfx) return;
        try{
            if(!soundCache.containsKey(filename)) {
                URL path = getClass().getClassLoader().getResource("sound/" + filename);
                if (path != null) {
                    AudioClip sfx = new AudioClip(path.toString());
                    sfx.setVolume(0.167);
                    soundCache.put(filename, sfx);
                }
            }
            if(soundCache.containsKey(filename)) {
                soundCache.get(filename).play();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Toggles the mute status of the background music.
     * @return The new mute status (true if muted, false if unmuted).
     */
    public boolean toggleMuteMusic(){
        muteMusic = !muteMusic;
        if(bgm != null){
            bgm.setMute(muteMusic);
        }
        return muteMusic;
    }

    /**
     * Toggles the mute status of the sound effects.
     * @return The new mute status (true if muted, false if unmuted).
     */
    public boolean toggleMuteSfx(){
        muteSfx = !muteSfx;
        return muteSfx;
    }

    /**
     * Returns the current mute status of the music.
     * @return true if music is muted, false otherwise.
     */
    public boolean isMuteMusic() {
        return muteMusic;
    }
}