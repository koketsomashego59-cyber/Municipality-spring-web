package config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.awt.Desktop;
import java.net.URI;

/**
 * Opens the home page in the default browser once the application has started.
 * Switch it off with app.open-browser=false in application.properties.
 */
@Component
public class BrowserLauncher {

    @Value("${app.open-browser:true}")
    private boolean openBrowser;

    @Value("${server.port:8080}")
    private int port;

    @EventListener(ApplicationReadyEvent.class)
    public void openHomePage() {
        if (!openBrowser) {
            return;
        }
        String url = "http://localhost:" + port + "/";
        System.out.println(">>> Application started. Opening " + url);

        // 1) Java's own desktop support
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(new URI(url));
                return;
            }
        } catch (Exception e) {
            System.out.println(">>> Desktop browse failed (" + e + "), trying the operating system instead.");
        }

        // 2) Ask the operating system to open the URL
        try {
            String os = System.getProperty("os.name", "").toLowerCase();
            ProcessBuilder pb;
            if (os.contains("win")) {
                pb = new ProcessBuilder("rundll32", "url.dll,FileProtocolHandler", url);
            } else if (os.contains("mac")) {
                pb = new ProcessBuilder("open", url);
            } else {
                pb = new ProcessBuilder("xdg-open", url);
            }
            pb.start();
        } catch (Exception e) {
            System.out.println(">>> Could not open the browser automatically. Go to " + url);
        }
    }
}
