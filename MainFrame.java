package WhatToEat;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private JComboBox<String> weatherBox;
    private JComboBox<String> timeBox;
    private JComboBox<String> moodBox;

    private RecommendationEngine engine;

    public MainFrame() {

        engine = new RecommendationEngine();

        setTitle("What Should I Eat Today?");
        setSize(500, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE); // tekan X untuk close pop
        setLocationRelativeTo(null); // keluar tengah screen

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2, 10, 10)); // 5 rows, 2 columns, 10px h & v ga


        panel.add(new JLabel("Weather"));
        weatherBox = new JComboBox<>(
                new String[]{"Panas", "Hujan", "Mendung"});
        panel.add(weatherBox);

        panel.add(new JLabel("Time"));
        timeBox = new JComboBox<>(
                new String[]{"Breakfast", "Lunch", "Dinner", "Just Wanna Eat"});
        panel.add(timeBox);

        panel.add(new JLabel("Mood"));
        moodBox = new JComboBox<>(
                new String[]{
                        "Craving Manis",
                        "Nak Nasi",
                        "Fast Food",
                        "Nak Ngopi",
                        "Kudap-Kudap"
                });
        panel.add(moodBox);

        JButton recommendBtn = new JButton("Recommend");
        JButton surpriseBtn = new JButton("Surprise Me");

        panel.add(recommendBtn);
        panel.add(surpriseBtn);

        add(panel);

        recommendBtn.addActionListener(e -> showRecommendation());

        surpriseBtn.addActionListener(e -> showSurpriseRecommendation());
    }

   private void showRecommendation() {

    String weather = weatherBox.getSelectedItem().toString();
    String time = timeBox.getSelectedItem().toString();
    String mood = moodBox.getSelectedItem().toString();

    Food food = engine.getRecommendation(mood);

    JPanel panel = new JPanel();
    panel.setBackground(new Color(255, 248, 220));
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

    JLabel title = new JLabel("🍴 FOOD RECOMMENDATION");
    JLabel foodLabel = new JLabel(food.getName());

    title.setFont(new Font("TimesNewRoman", Font.ITALIC, 12));
    foodLabel.setFont(new Font("TimesNewRoman", Font.ITALIC, 20));

    panel.add(title);
    panel.add(Box.createVerticalStrut(10));
    panel.add(new JLabel("Weather : " + weather));
    panel.add(new JLabel("Time : " + time));
    panel.add(new JLabel("Mood : " + mood));
    panel.add(Box.createVerticalStrut(15));
    panel.add(foodLabel);

    JOptionPane.showMessageDialog(
            this,
            panel,
            "Recommendation Result",
            JOptionPane.PLAIN_MESSAGE
    );
}

    private void showSurpriseRecommendation() {

        String[] moods = {
                "Craving Manis",
                "Nak Nasi",
                "Fast Food",
                "Nak Ngopi",
                "Kudap-Kudap"
        };

        int randomMood =
                (int) (Math.random() * moods.length); // untuk mood suprise

        Food food =
                engine.getRecommendation(moods[randomMood]);


                //start sini pop up untuk suprise
        JPanel panel = new JPanel();
panel.setBackground(new Color(173, 216, 230));
panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

JLabel title = new JLabel("I think I know what you want!!!");
title.setFont(new Font("TimesNewRoman", Font.ITALIC, 16));

JLabel foodLabel = new JLabel(food.getName());
foodLabel.setFont(new Font("TimesNewRoman", Font.ITALIC, 22));

panel.add(title);
panel.add(Box.createVerticalStrut(10));
panel.add(foodLabel);

JOptionPane.showMessageDialog(
        this,
        panel,
        "Suprise For You",
        JOptionPane.PLAIN_MESSAGE
);
    }
}