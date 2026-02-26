package logic;

import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.net.URL;


public class SoundLogic {
    private static SoundLogic instance;
    private MediaPlayer bgm;
    private boolean muteMusic;
    private boolean muteSfx;
    private SoundLogic(){}
    public static SoundLogic getInstance(){
        if(instance == null) instance = new SoundLogic();
        return instance;
    }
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
            }


        } catch (Exception e) {
            e.getStackTrace();
        }
    }
    public void playSFX(String filename){
        if(muteSfx) return;
        try{
            URL path = getClass().getClassLoader().getResource("sound/"+filename);
            if(path != null){
                Media media = new Media(path.toString());
                media.setOnError(() -> {
                    System.out.println("Media error: " + media.getError());
                });
                MediaPlayer sfx = new MediaPlayer(media);
                sfx.setOnError(() -> {
                    System.out.println("Player error: " + sfx.getError());
                });
                sfx.setVolume(0.167);
                sfx.setOnEndOfMedia(sfx::dispose);
                sfx.play();
            }
        } catch (Exception e) {
            e.getStackTrace();
        }

    }
    public boolean toggleMuteMusic(){
        muteMusic = !muteMusic;
        if(bgm != null){
            bgm.setMute(muteMusic);
        }
        return muteMusic;
    }
    public boolean toggleMuteSfx(){
        muteSfx = !muteSfx;
        return muteSfx;
    }
}
