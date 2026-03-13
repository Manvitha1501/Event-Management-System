package demo;

import java.awt.*;
import javax.swing.*;
import java.sql.*;

public class LOGIN {

    private JFrame frame;
    private JTextField textFieldOrganiser;
    private JPasswordField passwordFieldOrganiser;
    private JTextField textFieldParticipant;
    private JPasswordField passwordFieldParticipant;

    // Database credentials
    private static final String DB_URL = "jdbc:mysql://localhost:3306/event";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "harini@05";

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                LOGIN window = new LOGIN();
                window.frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public LOGIN() {
        initialize();
    }

    private void initialize() {
        frame = new JFrame();
        frame.setBounds(100, 100, 1311, 688);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JLabel lblOrganiserLogin = new JLabel("Organiser Login");
        lblOrganiserLogin.setFont(new Font("Microsoft YaHei", Font.BOLD, 35));
        lblOrganiserLogin.setBounds(177, 235, 310, 52);
        frame.getContentPane().add(lblOrganiserLogin);

        JLabel lblParticipantLogin = new JLabel("Participant Login");
        lblParticipantLogin.setFont(new Font("Microsoft YaHei", Font.BOLD, 35));
        lblParticipantLogin.setBounds(770, 235, 310, 52);
        frame.getContentPane().add(lblParticipantLogin);

        JLabel lblOrganiserUsername = new JLabel("Username");
        lblOrganiserUsername.setFont(new Font("Microsoft YaHei", Font.BOLD, 22));
        lblOrganiserUsername.setBounds(53, 336, 123, 44);
        frame.getContentPane().add(lblOrganiserUsername);

        JLabel lblOrganiserPassword = new JLabel("Password");
        lblOrganiserPassword.setFont(new Font("Microsoft YaHei", Font.BOLD, 22));
        lblOrganiserPassword.setBounds(53, 408, 123, 44);
        frame.getContentPane().add(lblOrganiserPassword);

        JLabel lblParticipantUsername = new JLabel("Username");
        lblParticipantUsername.setFont(new Font("Microsoft YaHei", Font.BOLD, 22));
        lblParticipantUsername.setBounds(697, 336, 123, 44);
        frame.getContentPane().add(lblParticipantUsername);

        JLabel lblParticipantPassword = new JLabel("Password");
        lblParticipantPassword.setFont(new Font("Microsoft YaHei", Font.BOLD, 22));
        lblParticipantPassword.setBounds(697, 408, 123, 44);
        frame.getContentPane().add(lblParticipantPassword);

        textFieldOrganiser = new JTextField();
        textFieldOrganiser.setFont(new Font("Microsoft YaHei", Font.PLAIN, 20));
        textFieldOrganiser.setBounds(208, 336, 363, 44);
        frame.getContentPane().add(textFieldOrganiser);

        passwordFieldOrganiser = new JPasswordField();
        passwordFieldOrganiser.setFont(new Font("Tahoma", Font.PLAIN, 20));
        passwordFieldOrganiser.setBounds(208, 407, 363, 38);
        frame.getContentPane().add(passwordFieldOrganiser);

        textFieldParticipant = new JTextField();
        textFieldParticipant.setFont(new Font("Microsoft YaHei", Font.PLAIN, 20));
        textFieldParticipant.setBounds(850, 336, 363, 44);
        frame.getContentPane().add(textFieldParticipant);

        passwordFieldParticipant = new JPasswordField();
        passwordFieldParticipant.setFont(new Font("Tahoma", Font.PLAIN, 20));
        passwordFieldParticipant.setBounds(850, 408, 363, 38);
        frame.getContentPane().add(passwordFieldParticipant);

        JButton organiserLoginButton = new JButton("Login");
        organiserLoginButton.setFont(new Font("Microsoft YaHei", Font.BOLD, 18));
        organiserLoginButton.setBounds(272, 522, 106, 38);
        organiserLoginButton.addActionListener(e -> organiserLogin());
        frame.getContentPane().add(organiserLoginButton);

        JButton participantLoginButton = new JButton("Login");
        participantLoginButton.setFont(new Font("Microsoft YaHei", Font.BOLD, 18));
        participantLoginButton.setBounds(778, 522, 106, 38);
        participantLoginButton.addActionListener(e -> participantLogin());
        frame.getContentPane().add(participantLoginButton);

        JButton btnSignIn = new JButton("Sign in");
        btnSignIn.addActionListener(e -> ParticipantRegister.main(null));
        btnSignIn.setFont(new Font("Microsoft YaHei", Font.BOLD, 18));
        btnSignIn.setBounds(1107, 522, 106, 38);
        frame.getContentPane().add(btnSignIn);

        JLabel lblNewUser = new JLabel("New User?");
        lblNewUser.setFont(new Font("Microsoft YaHei UI", Font.PLAIN, 18));
        lblNewUser.setBounds(995, 519, 93, 44);
        frame.getContentPane().add(lblNewUser);

        JLabel lblNewLabel = new JLabel("");
        lblNewLabel.setIcon(new ImageIcon("C:\\Users\\HRUTHIK\\Downloads\\EVENT090 (3).jpg"));
        lblNewLabel.setBounds(0, 0, 1302, 666);
        frame.getContentPane().add(lblNewLabel);
    }

    private void organiserLogin() {
        String username = textFieldOrganiser.getText();
        String password = new String(passwordFieldOrganiser.getPassword());
        String query = "SELECT * FROM organisercredentials WHERE organiserUserName = ? AND organiserPassword = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String organiserName = rs.getString("organiserName");
                MainOrganiserPage window = new MainOrganiserPage(organiserName);
                window.getFrame().setVisible(true);
                frame.dispose();
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid credentials for organiser.");
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error connecting to database.");
        }
    }

    private void participantLogin() {
        String username = textFieldParticipant.getText();
        String password = new String(passwordFieldParticipant.getPassword());
        String query = "SELECT * FROM nparticipantregisternew WHERE nparticipantregisternewUsername = ? AND nparticipantregisternewPassword = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // Create and open the ParticipantMainUi with both username and password
                ParticipantMainUi window = new ParticipantMainUi(username, password);
                window.setVisible(true); // Display the participant's main UI
                frame.setVisible(false); // Hide the login frame
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid credentials for participant.");
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error connecting to database.");
        }
    }
}
