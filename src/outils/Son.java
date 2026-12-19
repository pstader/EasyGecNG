package outils;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

/**
 * Plays a short sound from the application's resources.
 * Replaces java.applet.AudioClip, which is deprecated for removal in recent Java versions.
 */
public class Son
{
  private final URL url;

  public Son(String ressource)
  {
    url = Son.class.getResource(ressource);
  }

  /** Plays the sound once, without blocking. Does nothing if the sound cannot be played (for example, no audio device). */
  public void play()
  {
    if(url == null)
    {
      return;
    }
    try(InputStream in = new BufferedInputStream(url.openStream()))
    {
      AudioInputStream audio = AudioSystem.getAudioInputStream(in);
      Clip clip = AudioSystem.getClip();
      clip.open(audio);
      clip.addLineListener(event -> {
        if(event.getType() == javax.sound.sampled.LineEvent.Type.STOP)
        {
          clip.close();
        }
      });
      clip.start();
    }
    catch(Exception e)
    {
      System.err.println("Impossible de jouer le son " + url + " : " + e.getMessage());
    }
  }
}
