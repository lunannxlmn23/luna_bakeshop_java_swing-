package lunasbakeshop;

import javax.swing.*;
import java.awt.*;

public class LoadingScreen extends JFrame implements Runnable {

    private JProgressBar progressBar;
    private Thread thread;

    public LoadingScreen() {
        setTitle("Luna's Bakeshop - Loading");
        setSize(500, 200);
        setResizable(false);//user cant resize
        setLocationRelativeTo(null);//center
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main panel
        JPanel panel = new JPanel();
        panel.setBackground(new Color(255, 250, 240)); // Light bread-like background
        panel.setLayout(null);

        // Title
        JLabel title = new JLabel("Loading...");
        title.setBounds(180, 30, 200, 30);
        title.setFont(new Font("Verdana", Font.BOLD, 24));
        title.setForeground(new Color(50, 50, 50));//text color dark gray
        panel.add(title);//add label to panel

        // Progress bar
        progressBar = new JProgressBar();
        progressBar.setBounds(100, 90, 300, 30);
        progressBar.setForeground(new Color(74, 61, 45));//dark muted orange
        progressBar.setBackground(new Color(248, 230, 182));//light vivid orange
        progressBar.setStringPainted(true);//show percentage
        panel.add(progressBar);//add to panel

        add(panel);//add to window
        setVisible(true);

        thread = new Thread(this);
        thread.start();//call run method
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i <= 100; i++) {
                progressBar.setValue(i);//update bar to match percentage
                Thread.sleep(30); // Adjust speed of loading
            }
            // After loading completes, close the loading screen
            dispose();
            new LunaBakeshopPOS();
            // Here you can open the main app/dashboard
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Test the loading screen independently
    public static void main(String[] args) {
        new LoadingScreen();
    }
}
