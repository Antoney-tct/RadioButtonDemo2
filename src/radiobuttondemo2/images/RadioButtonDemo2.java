/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package radiobuttondemo2.images;

import java.awt.*;

import java.awt.event.*;
import javax.swing.*;

public class RadioButtonDemo2 extends JFrame {


    private JRadioButton rbBird, rbCat, rbDog, rbRabbit, rbPig;
    private JLabel lblImage;
    private ButtonGroup group;

    public RadioButtonDemo2() {
        initComponents();
    }

    private void initComponents() {

        // Window title
        setTitle("Radio Button Demo");

        // Close application when window closes
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Window size
        setSize(600, 400);

        // Center the window
        setLocationRelativeTo(null);

        // Create radio buttons
        rbBird = new JRadioButton("Bird");
        rbCat = new JRadioButton("Cat");
        rbDog = new JRadioButton("Dog");
        rbRabbit = new JRadioButton("Rabbit");
        rbPig = new JRadioButton("Pig");

        // Create ButtonGroup
        group = new ButtonGroup();
        group.add(rbBird);
        group.add(rbCat);
        group.add(rbDog);
        group.add(rbRabbit);
        group.add(rbPig);

        // Image label
        lblImage = new JLabel();
        lblImage.setPreferredSize(new Dimension(300,250));

        // Left Panel
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new GridLayout(5,1));

        leftPanel.add(rbBird);
        leftPanel.add(rbCat);
        leftPanel.add(rbDog);
        leftPanel.add(rbRabbit);
        leftPanel.add(rbPig);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout());

        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(lblImage, BorderLayout.CENTER);

        add(mainPanel);

        // Events
        rbBird.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showPet("Bird","bird.jpg");
            }
        });

        rbCat.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showPet("Cat","cat.jpg");
            }
        });

        rbDog.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showPet("Dog","dog.jpg");
            }
        });

        rbRabbit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showPet("Rabbit","rabbit.jpg");
            }
        });

        rbPig.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showPet("Pig","pig.jpg");
            }
        });

    }

    // Method to change image and show message
    private void showPet(String pet, String imageName) {
ImageIcon icon = new ImageIcon(
    getClass().getResource("/radiobuttondemo2/images/" + imageName)
);
       
        Image img = icon.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);

        lblImage.setIcon(new ImageIcon(img));

        JOptionPane.showMessageDialog(this,
                "You selected: " + pet,
                "Pet Selected",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {

    SwingUtilities.invokeLater(new Runnable() {

        @Override
        public void run() {
            new RadioButtonDemo2().setVisible(true);
        }

    });

}

}