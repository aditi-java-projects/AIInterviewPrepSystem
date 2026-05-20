package Interview;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class A_Login extends JFrame implements ActionListener {

    JTextField username;
    JPasswordField password;
    JButton login;

    A_Login() {

        setTitle("AI Interview Preparation System");

        getContentPane().setBackground(Color.WHITE);

        setLayout(null);

        JLabel heading = new JLabel("AI Interview Preparation System");

        heading.setBounds(40, 30, 400, 30);

        heading.setFont(new Font("Arial", Font.BOLD, 22));

        add(heading);

        JLabel user = new JLabel("Username:");

        user.setBounds(70, 100, 100, 30);

        add(user);

        username = new JTextField();

        username.setBounds(170, 100, 180, 30);

        add(username);

        JLabel pass = new JLabel("Password:");

        pass.setBounds(70, 150, 100, 30);

        add(pass);

        password = new JPasswordField();

        password.setBounds(170, 150, 180, 30);

        add(password);

        login = new JButton("Login");

        login.setBounds(170, 220, 120, 35);

        login.addActionListener(this);

        add(login);

        setSize(450, 350);

        setLocation(450, 200);

        setVisible(true);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent ae) {

        String user = username.getText();

        String pass = password.getText();

        if(user.equals("admin") && pass.equals("1234")) {

            new B_Dashboard();

            setVisible(false);

        }

        else {

            JOptionPane.showMessageDialog(null,
                    "Invalid Login");

        }
    }

    public static void main(String[] args) {

        new A_Login();

    }
}