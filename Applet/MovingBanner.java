import java.awt.*;
import java.applet.*;

public class MovingBanner extends Applet implements Runnable {
    private String message = "Welcome to the Moving Banner Applet! ";
    private Thread thread;
    private boolean stopFlag = false;

    @Override
    public void init() {
        thread = new Thread(this); // Create a new thread
        thread.start(); // Start the thread
    }

    @Override
    public void run() {
        while (!stopFlag) {
            try {
                // Scroll the message by shifting it one character to the left
                message = message.substring(1) + message.charAt(0);
                repaint(); // Redraw the applet
                Thread.sleep(300); // Delay for smooth scrolling
            } catch (InterruptedException e) {
                System.err.println("Thread interrupted: " + e.getMessage());
            }
        }
    }

    @Override
    public void paint(Graphics g) {
        g.drawString(message, 20, 50); // Display the moving text
    }

    @Override
    public void stop() {
        stopFlag = true; // Stop the thread when the applet is stopped
    }
}
