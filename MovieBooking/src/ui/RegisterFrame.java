package ui;

import model.User;
import service.AuthService;

import javax.swing.*;

public class RegisterFrame extends JFrame {

    JTextField nameField;
    JTextField emailField;
    JTextField phoneField;

    JPasswordField passwordField;

    JButton registerBtn;

    AuthService authService =
            new AuthService();

    public RegisterFrame() {

        setTitle("Register");

        setSize(400, 450);

        setLayout(null);

        setLocationRelativeTo(null);

        JLabel title =
                new JLabel("REGISTER");

        title.setBounds(150, 20, 100, 30);

        add(title);

        JLabel name =
                new JLabel("Name");

        name.setBounds(50, 80, 100, 30);

        add(name);

        nameField =
                new JTextField();

        nameField.setBounds(150, 80, 180, 30);

        add(nameField);

        JLabel email =
                new JLabel("Email");

        email.setBounds(50, 130, 100, 30);

        add(email);

        emailField =
                new JTextField();

        emailField.setBounds(150, 130, 180, 30);

        add(emailField);

        JLabel phone =
                new JLabel("Phone");

        phone.setBounds(50, 180, 100, 30);

        add(phone);

        phoneField =
                new JTextField();

        phoneField.setBounds(150, 180, 180, 30);

        add(phoneField);

        JLabel password =
                new JLabel("Password");

        password.setBounds(50, 230, 100, 30);

        add(password);

        passwordField =
                new JPasswordField();

        passwordField.setBounds(150, 230, 180, 30);

        add(passwordField);

        registerBtn =
                new JButton("Register");

        registerBtn.setBounds(130, 320, 120, 35);

        add(registerBtn);

        registerBtn.addActionListener(e -> {

            User user = new User(
                    nameField.getText(),
                    emailField.getText(),
                    String.valueOf(
                            passwordField.getPassword()
                    ),
                    phoneField.getText(),
                    "user"
            );

            boolean result =
                    authService.register(user);

            if (result) {

                JOptionPane.showMessageDialog(
                        this,
                        "Registration Successful"
                );

                new LoginFrame();

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Registration Failed"
                );
            }
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setVisible(true);
    }
}