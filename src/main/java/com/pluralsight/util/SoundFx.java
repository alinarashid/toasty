package com.pluralsight.util;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.net.URL;

// Little sound effects from .wav files in src/main/resources/sounds
public class SoundFx {

    // Plays one .wav file in the background
    private static void play(String fileName) {
        try {
            // Find the file inside resources (Maven copies it into target/classes)
            URL url = SoundFx.class.getResource("/sounds/" + fileName);

            // Load the file, get a Clip (a sound player), and give it the audio
            AudioInputStream audio = AudioSystem.getAudioInputStream(url);
            Clip clip = AudioSystem.getClip();
            clip.open(audio);

            // start() plays in the background, so the app keeps going
            clip.start();
        } catch (Exception e) {
            // No sound available? Keep going :)
        }
    }

    // Toasty opens
    public static void intro() {
        play("intro.wav");
    }

    // Meat sizzles, every other topping pops
    public static void toppingAdded(String category) {
        if (category.equals("meat")) {
            play("sizzle.wav");
        } else {
            play("pop.wav");
        }
    }

    // The toast is done
    public static void toastDone() {
        play("ding.wav");
    }

    // The order is confirmed
    public static void orderConfirmed() {
        play("order.wav");
    }
}
