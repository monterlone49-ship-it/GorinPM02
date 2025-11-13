package magnit;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import java.awt.Graphics;
import java.awt.Image;
import javax.imageio.ImageIO;
import java.io.IOException;

public class Magnit extends JFrame {
    
    private static Magnit game_window;
    private static long last_frame_time;
    private static Image magnit_bg;
    private static Image snowflake;
    private static final int SNOWFLAKE_COUNT = 10;
    private static float[] snow_x = new float[SNOWFLAKE_COUNT];
    private static float[] snow_y = new float[SNOWFLAKE_COUNT];
    private static float[] snow_speed = new float[SNOWFLAKE_COUNT];
    private static float[] snow_size = new float[SNOWFLAKE_COUNT];
    private static float[] snow_sway = new float[SNOWFLAKE_COUNT];
    
    public static void main(String[] args) throws IOException {
        magnit_bg = ImageIO.read(Magnit.class.getResourceAsStream("magnit1280x720.jpg"));
        snowflake = ImageIO.read(Magnit.class.getResourceAsStream("snow.png"));
        
        game_window = new Magnit();
        game_window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        game_window.setTitle("Магнит - Абдулаев Армани");
        game_window.setLocation(100, 50);
        game_window.setSize(1200, 700);
        game_window.setResizable(false);
        
        last_frame_time = System.nanoTime();
        GameField game_field = new GameField();
        game_window.add(game_field);
        
        initializeSnowflakes();
        
        game_window.setVisible(true);
    }
    
    private static void initializeSnowflakes() {
        for (int i = 0; i < SNOWFLAKE_COUNT; i++) {
            snow_x[i] = (float)(Math.random() * 1200);
            snow_y[i] = (float)(-100 - Math.random() * 500);
            snow_speed[i] = (float)(50 + Math.random() * 100);
            snow_size[i] = (float)(0.3 + Math.random() * 0.7);
            snow_sway[i] = (float)(Math.random() * Math.PI * 2);
        }
    }
    
    private static void onRepaint(Graphics g, int panelWidth, int panelHeight) {
        long current_time = System.nanoTime();
        float delta_time = (current_time - last_frame_time) * 0.000000001f;
        last_frame_time = current_time;
        
        double bgAspectRatio = 1280.0 / 720.0;
        int bgWidth = panelWidth;
        int bgHeight = (int)(bgWidth / bgAspectRatio);
        
        if (bgHeight > panelHeight) {
            bgHeight = panelHeight;
            bgWidth = (int)(bgHeight * bgAspectRatio);
        }
        
        int bgX = (panelWidth - bgWidth) / 2;
        int bgY = (panelHeight - bgHeight) / 2;
        
        g.drawImage(magnit_bg, bgX, bgY, bgWidth, bgHeight, null);
        
        for (int i = 0; i < SNOWFLAKE_COUNT; i++) {
            snow_y[i] += snow_speed[i] * delta_time;
            snow_sway[i] += delta_time * 2;
            
            float swayOffset = (float)(Math.sin(snow_sway[i]) * 30);
            
            if (snow_y[i] > panelHeight + 100) {
                snow_y[i] = -100;
                snow_x[i] = (float)(Math.random() * panelWidth);
            }
            
            int flakeSize = (int)(96 * snow_size[i]);
            int drawX = (int)(snow_x[i] + swayOffset);
            int drawY = (int)snow_y[i];
            
            g.drawImage(snowflake, drawX, drawY, flakeSize, flakeSize, null);
        }
    }
    
    public static class GameField extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            onRepaint(g, getWidth(), getHeight());
            repaint();
        }
    }
}
