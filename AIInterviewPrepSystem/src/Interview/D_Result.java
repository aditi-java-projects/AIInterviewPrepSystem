package Interview;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;

public class D_Result extends JFrame {

    D_Result(int score) {

        setTitle("Result");

        getContentPane().setBackground(Color.WHITE);

        setLayout(null);

        JLabel heading = new JLabel(
                "Interview Result");

        heading.setBounds(120, 40, 300, 30);

        heading.setFont(new Font(
                "Arial", Font.BOLD, 24));

        add(heading);

        JLabel result = new JLabel(
                "Your Score: " + score + "/2");

        result.setBounds(140, 120, 250, 30);

        result.setFont(new Font(
                "Arial", Font.BOLD, 20));

        add(result);

        String feedbackText;

        if(score == 2) {

            feedbackText =
                    "Excellent! You are interview ready.";

        }

        else if(score == 1) {

            feedbackText =
                    "Good performance. Improve Java concepts.";

        }

        else {

            feedbackText =
                    "Need more practice in Java basics.";
        }

        JLabel feedback = new JLabel(feedbackText);

        feedback.setBounds(40, 180, 400, 30);

        feedback.setFont(new Font(
                "Arial", Font.PLAIN, 16));

        add(feedback);

        JLabel progress = new JLabel(
                "Performance Growth: Improving");

        progress.setBounds(70, 230, 320, 30);

        progress.setFont(new Font(
                "Arial", Font.BOLD, 18));

        add(progress);

        try {

            FileWriter writer =
                    new FileWriter("score.txt", true);

            writer.write(
                    "Score: " + score + "\n");

            writer.close();

        }

        catch(IOException e) {

            System.out.println(e);
        }


        setSize(500, 380);

        setLocation(450, 200);

        setVisible(true);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}