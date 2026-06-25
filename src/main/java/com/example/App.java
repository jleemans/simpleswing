package com.example;

import javax.swing.*;
import javax.xml.bind.DatatypeConverter; // Part of Java SE 8; removed in Java 11
import java.awt.*;

public class App {

    public static void main(String[] args) {
        // DatatypeConverter exists in Java 8 but was removed in Java 11,
        // so this will fail to compile or run on Java 11+.
        String message = new String(DatatypeConverter.parseBase64Binary("SGVsbG8gV29ybGQ="));

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Hello World");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);

            JPanel panel = new JPanel(new BorderLayout(20, 20));
            panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            JLabel label = new JLabel(message, SwingConstants.CENTER);
            label.setFont(new Font("Dialog", Font.PLAIN, 18));

            JButton closeButton = new JButton("Close");
            closeButton.addActionListener(e -> System.exit(0));

            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
            buttonPanel.add(closeButton);

            panel.add(label, BorderLayout.CENTER);
            panel.add(buttonPanel, BorderLayout.SOUTH);

            frame.add(panel);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
