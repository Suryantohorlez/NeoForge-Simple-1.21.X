package net.hioenurs.simplemod.coloring;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

public class TextureColorer {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Colorer For The Textures");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setResizable(false);

        // Load and set icon
        URL iconURL = TextureColorer.class.getResource("/assets/simplemod/textures/item/custom_item/paint_brush.png");
        if (iconURL != null) {
            frame.setIconImage(new ImageIcon(iconURL).getImage());
        } else {
            System.err.println("Icon not found!");
        }
        // Panel and checkboxes
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        JPanel imagePanel = new JPanel();
        JCheckBox itemCheckBox = new JCheckBox("Item");
        JCheckBox blockCheckBox = new JCheckBox("Block");
        JCheckBox cropCheckBox = new JCheckBox("Crop");
        JCheckBox entityCheckBox = new JCheckBox("Entity");
        JCheckBox armorCheckBox = new JCheckBox("Armor");
        JButton imageButton = new JButton("Get Image");
        JButton grayscaleButton = new JButton("Grayscale");
        JButton colorButton = new JButton("Color");
        JLabel itemLabel = new JLabel();
        panel.add(itemCheckBox, BorderLayout.NORTH);
        panel.add(blockCheckBox,BorderLayout.NORTH);
        panel.add(imageButton, BorderLayout.SOUTH);
        panel.add(cropCheckBox, BorderLayout.NORTH);
        panel.add(entityCheckBox, BorderLayout.SOUTH);
        panel.add(armorCheckBox, BorderLayout.NORTH);
        panel.add(colorButton, BorderLayout.SOUTH);
        panel.add(grayscaleButton, BorderLayout.SOUTH);
        imagePanel.add(itemLabel);
        URL TextureUrl = null;


        imageButton.addActionListener(e -> {
            URL textureDirURL = TextureColorer.class.getResource("/assets/simplemod/textures");
            if (textureDirURL == null) {
                JOptionPane.showMessageDialog(frame, "Texture directory not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                File textureDir = new File(textureDirURL.toURI());
                JFileChooser fileChooser = new JFileChooser(textureDir);
                int result = fileChooser.showOpenDialog(frame);
                if (result == JFileChooser.APPROVE_OPTION) {
                    File selectedFile = fileChooser.getSelectedFile();
                    try {
                        URL fileUrl = selectedFile.toURI().toURL();
                        ImageIcon textureIcon = new ImageIcon(fileUrl);
                        itemLabel.setIcon(textureIcon);
                        itemLabel.setText(selectedFile.getName());
                        itemLabel.setSize(500, 500);
                        imagePanel.revalidate();
                        imagePanel.repaint();

                        // You can use this URL to load an ImageIcon, etc.
                    } catch (MalformedURLException ex) {
                        ex.printStackTrace();
                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Failed to open texture directory.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        frame.add(panel, BorderLayout.WEST);
        frame.add(imagePanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }
}
