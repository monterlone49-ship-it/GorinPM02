package qq;
import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        // Создание главного окна
        JFrame frame = new JFrame("Два изображения");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 400);
        frame.setLayout(new FlowLayout());
        
        try {
            // Загружаем первое изображение
            ImageIcon bratIcon = new ImageIcon("brat.png");
            JLabel bratLabel = new JLabel(bratIcon);
            
            // Загружаем второе изображение
            ImageIcon snickersIcon = new ImageIcon("snickers.png");
            JLabel snickersLabel = new JLabel(snickersIcon);
            
            // Добавляем изображения на панель
            JPanel panel = new JPanel();
            panel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
            panel.add(bratLabel);
            panel.add(snickersLabel);
            
            frame.add(panel);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Ошибка загрузки изображений: " + e.getMessage());
        }
        
        // Центрируем окно и делаем видимым
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}