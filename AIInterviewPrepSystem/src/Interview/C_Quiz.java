package Interview;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

public class C_Quiz extends JFrame implements ActionListener {

    JLabel questionLabel;

    JLabel timerLabel;

    JRadioButton op1, op2, op3, op4;

    ButtonGroup group;

    JButton next;

    ArrayList<Question> questions =
            new ArrayList<>();

    int current = 0;

    int score = 0;

    int timeLeft = 15;

    C_Quiz() {

        setTitle("Interview Quiz");

        getContentPane().setBackground(Color.WHITE);

        setLayout(null);

        questions.add(new Question(
                "Which keyword is used for inheritance in Java?",
                "this",
                "super",
                "extends",
                "implements",
                3
        ));

        questions.add(new Question(
                "Which collection stores unique values?",
                "ArrayList",
                "Set",
                "Queue",
                "Vector",
                2
        ));

        Collections.shuffle(questions);

        timerLabel = new JLabel("Time Left: 15");

        timerLabel.setBounds(400, 20, 150, 30);

        timerLabel.setFont(new Font(
                "Arial", Font.BOLD, 18));

        add(timerLabel);


        questionLabel = new JLabel();

        questionLabel.setBounds(50, 60, 500, 30);

        add(questionLabel);

        op1 = new JRadioButton();

        op1.setBounds(70, 120, 300, 30);

        add(op1);

        op2 = new JRadioButton();

        op2.setBounds(70, 160, 300, 30);

        add(op2);

        op3 = new JRadioButton();

        op3.setBounds(70, 200, 300, 30);

        add(op3);

        op4 = new JRadioButton();

        op4.setBounds(70, 240, 300, 30);

        add(op4);

        group = new ButtonGroup();

        group.add(op1);

        group.add(op2);

        group.add(op3);

        group.add(op4);

        next = new JButton("Next");

        next.setBounds(180, 320, 120, 35);

        next.addActionListener(this);

        add(next);

        loadQuestion();
        startTimer();

        setSize(600, 450);

        setLocation(350, 150);

        setVisible(true);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    void loadQuestion() {

        group.clearSelection();

        Question q = questions.get(current);

        questionLabel.setText(q.question);

        op1.setText(q.option1);

        op2.setText(q.option2);

        op3.setText(q.option3);

        op4.setText(q.option4);
    }

    int getSelectedAnswer() {

        if(op1.isSelected()) return 1;

        if(op2.isSelected()) return 2;

        if(op3.isSelected()) return 3;

        if(op4.isSelected()) return 4;

        return 0;
    }

    public void actionPerformed(ActionEvent ae) {

        int answer = getSelectedAnswer();

        if(answer ==
                questions.get(current).correctAnswer) {

            score++;

        }

        current++;

        if(current == questions.size()) {

            new D_Result(score);

            setVisible(false);

        }

        else {

            loadQuestion();
        }
    }

     void startTimer() {

        timeLeft = 15;

        Timer timer = new Timer();

        timer.scheduleAtFixedRate(new TimerTask() {

            public void run() {

                SwingUtilities.invokeLater(() -> {

                    timerLabel.setText("");

                    timerLabel.setText(
                            "Time Left: " + timeLeft);

                    timeLeft--;

                });

            }

        }, 0, 1000);
    }
}