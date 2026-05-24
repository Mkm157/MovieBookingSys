package ui;

import service.AuthService;

import javax.swing.*;

public class LoginFrame extends JFrame {

    JTextField emailField;
    JPasswordField passwordField;

    JButton loginBtn;
    JButton registerBtn;

    AuthService authService =
            new AuthService();

    public LoginFrame() {

        setTitle("Movie Ticket Booking");

        setSize(400, 300);

        setLayout(null);

        setLocationRelativeTo(null);

        JLabel title =
                new JLabel("LOGIN");

        title.setBounds(170, 20, 100, 30);

        add(title);

        JLabel email =
                new JLabel("Email");

        email.setBounds(50, 80, 100, 30);

        add(email);

        emailField =
                new JTextField();

        emailField.setBounds(150, 80, 180, 30);

        add(emailField);

        JLabel password =
                new JLabel("Password");

        password.setBounds(50, 130, 100, 30);

        add(password);

        passwordField =
                new JPasswordField();

        passwordField.setBounds(150, 130, 180, 30);

        add(passwordField);

        loginBtn =
                new JButton("Login");

        loginBtn.setBounds(60, 200, 100, 30);

        add(loginBtn);

        registerBtn =
                new JButton("Register");

        registerBtn.setBounds(200, 200, 100, 30);

        add(registerBtn);

        loginBtn.addActionListener(e -> {

            String emailText =
                    emailField.getText();

            String passText =
                    String.valueOf(
                            passwordField.getPassword()
                    );

            boolean success =
                    authService.login(
                            emailText,
                            passText
                    );

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Login Successful"
                );

                new DashboardFrame();

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Credentials"
                );
            }
        });

        registerBtn.addActionListener(e -> {

            new RegisterFrame();

            dispose();
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setVisible(true);
    }
}