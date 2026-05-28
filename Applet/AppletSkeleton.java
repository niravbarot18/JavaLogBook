import java.applet.Applet;
import java.awt.Graphics;
import java.awt.Rectangle;

public class AppletSkeleton extends Applet{

    // Called when the applet is first loaded
    @Override
    public void init() {
        System.out.println("Applet initialized");
    }

    // Called when the applet starts or is displayed
    @Override
    public void start() {
        System.out.println("Applet started");
    }

    // Called when the applet is stopped or moved out of view
    @Override
    public void stop() {
        System.out.println("Applet stopped");
    }

    // Called when the applet is destroyed (e.g., when the browser is closed)
    @Override
    public void destroy() {
        System.out.println("Applet destroyed");
    }

    // Graphics content to be displayed on the applet window
    public void paint(Graphics g) {
        g.drawOval(100,100,100,100);
        g.drawRect(60, 60, 200, 200);
        g.drawString("Hello There", 20, 20);
    }
}
