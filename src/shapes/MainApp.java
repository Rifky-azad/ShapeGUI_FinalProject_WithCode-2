package shapes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MainApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainApp::buildGUI);
    }

    public static void buildGUI() {
        JFrame frame = new JFrame("Shape Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);

        String[] shapes = {"Circle", "Square", "Triangle", "Rectangle", "Sphere", "Cube", "Cone", "Cylinder", "Torus"};
        JComboBox<String> shapeBox = new JComboBox<>(shapes);
        JTextField param1 = new JTextField(5);
        JTextField param2 = new JTextField(5);
        JLabel resultLabel = new JLabel("Result will appear here.");
        JLabel imageLabel = new JLabel();

        JButton calculate = new JButton("Calculate Area");
        calculate.addActionListener((ActionEvent e) -> {
            try {
                String shapeName = (String) shapeBox.getSelectedItem();
                double p1 = Double.parseDouble(param1.getText());
                double p2 = param2.getText().isEmpty() ? 0 : Double.parseDouble(param2.getText());
                Shape shape = ShapeFactory.createShape(shapeName, p1, p2);
                resultLabel.setText(shape.getName() + " Area: " + shape.calculateArea());
                ImageIcon icon = new ImageIcon("images/" + shapeName.toLowerCase() + ".png");
                imageLabel.setIcon(icon);
            } catch (Exception ex) {
                resultLabel.setText("Error: " + ex.getMessage());
            }
        });

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 2));
        panel.add(new JLabel("Shape:"));
        panel.add(shapeBox);
        panel.add(new JLabel("Param 1:"));
        panel.add(param1);
        panel.add(new JLabel("Param 2:"));
        panel.add(param2);
        panel.add(calculate);
        panel.add(resultLabel);
        panel.add(imageLabel);

        frame.getContentPane().add(panel);
        frame.setVisible(true);
    }
}