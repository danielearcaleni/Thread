/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thread;
import javax.swing.JLabel;
import javax.swing.JProgressBar;
import java.util.Random;
/**
 *
 * @author compu
 */


public class Contatore implements Runnable {

    private final JLabel label;
    private final JProgressBar progressBar;
    private final Random random = new Random();

    public Contatore(JLabel label, JProgressBar progressBar) {
        this.label = label;
        this.progressBar = progressBar;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 100; i++) {
            label.setText(String.valueOf(i));
            progressBar.setValue(i);

            try {
                Thread.sleep(10 + random.nextInt(91));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}