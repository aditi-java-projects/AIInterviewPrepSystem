package Interview;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class B_Dashboard extends JFrame implements ActionListener {

    JButton startQuiz, exit;

    B_Dashboard() {

        setTitle("Dashboard");

        getContentPane().setBackground(Color.WHITE);

        setLayout(null);

        JLabel heading = new JLabel("Dashboard");

        heading.setBounds(140, 30, 200, 30);

        heading.setFont(new Font("Arial", Font.BOLD, 24));

        add(heading);

        JLabel streak = new JLabel(
                "Current Practice Streak: 3 Days");

        streak.setBounds(70, 80, 300, 30);

        streak.setFont(new Font("Arial", Font.PLAIN, 16));

        add(streak);

        startQuiz = new JButton(
                "Start Interview Quiz");

        startQuiz.setBounds(90, 140, 220, 40);

        startQuiz.addActionListener(this);

        add(startQuiz);

        exit = new JButton("Exit");

        exit.setBounds(90, 210, 220, 40);

        exit.addActionListener(this);

        add(exit);

        setSize(420, 350);

        setLocation(500, 250);

        setVisible(true);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent ae) {

        if(ae.getSource() == startQuiz) {

            new C_Quiz();

            setVisible(false);

        }

        else if(ae.getSource() == exit) {

            System.exit(0);

        }
    }
}