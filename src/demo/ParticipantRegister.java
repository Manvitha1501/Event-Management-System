package demo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class ParticipantRegister {

    private JFrame frame;
    private JTextField textField;
    private JTextField textField_1;
    private JTextField textField_2;
    private JTextField textField_3;
    private JTextField textField_4;
    private JPasswordField passwordField;
    private JComboBox<String> comboBox;

    // Database credentials
    private static final String DB_URL = "jdbc:mysql://localhost:3306/event";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "harini@05";

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    ParticipantRegister window = new ParticipantRegister();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public ParticipantRegister() {
        initialize();
    }

    private void initialize() {
        frame = new JFrame();
        frame.setBounds(100, 100, 1290, 690);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JLabel lblNewLabel = new JLabel("Create a Participant Account");
        lblNewLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 35));
        lblNewLabel.setBounds(630, 90, 508, 47);
        frame.getContentPane().add(lblNewLabel);

        JLabel lblNewLabel_2 = new JLabel("Name");
        lblNewLabel_2.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
        lblNewLabel_2.setBounds(595, 148, 73, 28);
        frame.getContentPane().add(lblNewLabel_2);

        JLabel lblNewLabel_2_1 = new JLabel("Roll Number");
        lblNewLabel_2_1.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
        lblNewLabel_2_1.setBounds(595, 204, 136, 28);
        frame.getContentPane().add(lblNewLabel_2_1);

        JLabel lblNewLabel_2_1_4 = new JLabel("Department");
        lblNewLabel_2_1_4.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
        lblNewLabel_2_1_4.setBounds(595, 255, 136, 28);
        frame.getContentPane().add(lblNewLabel_2_1_4);

        JLabel lblNewLabel_2_1_1 = new JLabel("Username");
        lblNewLabel_2_1_1.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
        lblNewLabel_2_1_1.setBounds(595, 305, 112, 28);
        frame.getContentPane().add(lblNewLabel_2_1_1);

        JLabel lblNewLabel_2_1_2 = new JLabel("Email");
        lblNewLabel_2_1_2.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
        lblNewLabel_2_1_2.setBounds(595, 355, 164, 28);
        frame.getContentPane().add(lblNewLabel_2_1_2);

        JLabel lblNewLabel_2_1_3 = new JLabel("Mobile Number");
        lblNewLabel_2_1_3.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
        lblNewLabel_2_1_3.setBounds(595, 406, 177, 28);
        frame.getContentPane().add(lblNewLabel_2_1_3);

        JLabel lblNewLabel_2_1_3_1 = new JLabel("Create Password");
        lblNewLabel_2_1_3_1.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
        lblNewLabel_2_1_3_1.setBounds(595, 457, 177, 28);
        frame.getContentPane().add(lblNewLabel_2_1_3_1);

        textField = new JTextField();
        textField.setFont(new Font("Tahoma", Font.PLAIN, 19));
        textField.setBounds(810, 148, 328, 28);
        frame.getContentPane().add(textField);

        textField_1 = new JTextField();
        textField_1.setFont(new Font("Tahoma", Font.PLAIN, 19));
        textField_1.setBounds(810, 204, 328, 28);
        frame.getContentPane().add(textField_1);

        textField_2 = new JTextField();
        textField_2.setFont(new Font("Tahoma", Font.PLAIN, 19));
        textField_2.setBounds(810, 305, 328, 28);
        frame.getContentPane().add(textField_2);

        textField_3 = new JTextField();
        textField_3.setFont(new Font("Tahoma", Font.PLAIN, 19));
        textField_3.setBounds(810, 355, 328, 28);
        frame.getContentPane().add(textField_3);

        textField_4 = new JTextField();
        textField_4.setFont(new Font("Tahoma", Font.PLAIN, 19));
        textField_4.setBounds(810, 406, 328, 28);
        frame.getContentPane().add(textField_4);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Tahoma", Font.BOLD, 19));
        passwordField.setBounds(810, 457, 328, 28);
        frame.getContentPane().add(passwordField);

        String[] departments = {
                "Artificial Intelligence and Data Science",
                "Biomedical Engineering",
                "Chemical Engineering",
                "Civil Engineering",
                "Computer Science and Engineering",
                "Computer Science and Engineering - Data Science",
                "Computer Science and Engineering - Artificial Intelligence and Machine Learning",
                "Computer Science and Business Systems",
                "Electrical and Electronics Engineering",
                "Electronics and Communication Engineering",
                "Information Technology",
                "Mechanical Engineering",
                "Physical Education",
                "Master of Business Administration",
                "Basic Sciences and Humanities"
        };
        comboBox = new JComboBox<>(departments);
        comboBox.setBounds(810, 255, 328, 28);
        frame.getContentPane().add(comboBox);

        JButton btnRegister = new JButton("Register");
        btnRegister.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                registerParticipant();
            }
        });
        btnRegister.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
        btnRegister.setBounds(810, 514, 126, 37);
        frame.getContentPane().add(btnRegister);

        JButton btnBack = new JButton("Back");
        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                LOGIN.main(null);
            }
        });
        btnBack.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
        btnBack.setBounds(1012, 514, 126, 37);
        frame.getContentPane().add(btnBack);

        JLabel lblNewLabel_1 = new JLabel("");
        lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\HRUTHIK\\Downloads\\EVENT090 (5).jpg"));
        lblNewLabel_1.setBounds(0, 0, 1306, 652);
        frame.getContentPane().add(lblNewLabel_1);
    }

    private void registerParticipant() {
        String name = textField.getText();
        String rollNo = textField_1.getText();
        String department = (String) comboBox.getSelectedItem();
        String username = textField_2.getText();
        String email = textField_3.getText();
        String mobile = textField_4.getText();
        String password = new String(passwordField.getPassword());

        if (name.isEmpty() || rollNo.isEmpty() || department == null || username.isEmpty() || email.isEmpty() || mobile.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!isStrongPassword(password)) {
            JOptionPane.showMessageDialog(frame, "Password must have at least 8 characters, including letters and numbers.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String checkUserQuery = "SELECT COUNT(*) FROM nparticipantregisternew WHERE nparticipantregisternewUsername = ?";
        String participantQuery = "INSERT INTO nparticipantregisternew (nparticipantregisternewName, nparticipantregisternewRoll, nparticipantregisternewCollege, nparticipantregisternewUsername, nparticipantregisternewEmail, nparticipantregisternewMobile, nparticipantregisternewPassword) VALUES (?, ?, ?, ?, ?, ?, ?)";
        String credentialsQuery = "INSERT INTO logincredentials (ParticipantUsernames, ParticipantPassword) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
             PreparedStatement checkUserStmt = conn.prepareStatement(checkUserQuery)) {

            checkUserStmt.setString(1, username);
            ResultSet rs = checkUserStmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                JOptionPane.showMessageDialog(frame, "Username already exists.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try (PreparedStatement participantStmt = conn.prepareStatement(participantQuery);
                 PreparedStatement credentialsStmt = conn.prepareStatement(credentialsQuery)) {

                participantStmt.setString(1, name);
                participantStmt.setString(2, rollNo);
                participantStmt.setString(3, department);
                participantStmt.setString(4, username);
                participantStmt.setString(5, email);
                participantStmt.setString(6, mobile);
                participantStmt.setString(7, password);

                participantStmt.executeUpdate();

                credentialsStmt.setString(1, username);
                credentialsStmt.setString(2, password);
                credentialsStmt.executeUpdate();

                JOptionPane.showMessageDialog(frame, "Participant registered successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
                ParticipantMainUi.main(null);
                frame.dispose();

            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Database error occurred.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean isStrongPassword(String password) {
        return password.length() >= 8 && password.matches(".*[a-zA-Z].*") && password.matches(".*\\d.*");
    }

    private void clearFields() {
        textField.setText("");
        textField_1.setText("");
        comboBox.setSelectedIndex(0);
        textField_2.setText("");
        textField_3.setText("");
        textField_4.setText("");
        passwordField.setText("");
    }
}
