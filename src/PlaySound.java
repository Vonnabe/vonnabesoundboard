import javax.sound.sampled.*;
import java.io.File;

public class PlaySound {
    public void play(String fileName){
        try{
        File file = new File("sounds/" + fileName +".wav");
        AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
        Clip clip = AudioSystem.getClip();
        clip.open(audioStream); 
        clip.start();
        System.out.println("Playing Right Now: " + fileName);
    }
        catch(Exception e){
            System.out.println("Error playing sound: " + e.getMessage());
        }
}   
}
