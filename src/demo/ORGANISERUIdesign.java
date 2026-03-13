package demo;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.TextArea;
import java.awt.TextField;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import java.sql.*;
import javax.swing.JComboBox;

public class ORGANISERUIdesign {

    private JFrame frame;

    // Department list for the ComboBox
    private static final String[] departments = {
        "All",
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

    // Event type list for the ComboBox
    private static final String[] eventTypes = {
        "Hackathon", "Workshop", "Technical Event", "Conference"
    };

    // Declare the ComboBoxes at the class level
    private JComboBox<String> comboBox;
    private JComboBox<String> comboBox_1;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    ORGANISERUIdesign window = new ORGANISERUIdesign();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public ORGANISERUIdesign() {
        initialize();
    }

    private void initialize() {
        frame = new JFrame();
        frame.getContentPane().setFont(new Font("Tahoma", Font.PLAIN, 14));
        frame.setBounds(100, 100, 1289, 689);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        // Labels
        JLabel lblHostedBy = new JLabel("Type of the Event");
        lblHostedBy.setFont(new Font("Microsoft YaHei", Font.BOLD, 21));
        lblHostedBy.setBounds(84, 192, 190, 36);
        frame.getContentPane().add(lblHostedBy);
        
        JLabel lblNameOfThe = new JLabel("Name of the Event");
        lblNameOfThe.setFont(new Font("Microsoft YaHei", Font.BOLD, 21));
        lblNameOfThe.setBounds(84, 110, 201, 36);
        frame.getContentPane().add(lblNameOfThe);
        
        JLabel lblEventDate = new JLabel("Departments");
        lblEventDate.setFont(new Font("Microsoft YaHei", Font.BOLD, 21));
        lblEventDate.setBounds(84, 268, 157, 36);
        frame.getContentPane().add(lblEventDate);
        
        JLabel lblTeamSize = new JLabel("Event Date");
        lblTeamSize.setFont(new Font("Microsoft YaHei", Font.BOLD, 21));
        lblTeamSize.setBounds(84, 347, 157, 36);
        frame.getContentPane().add(lblTeamSize);
        
        JLabel lblSummary = new JLabel("Team Size");
        lblSummary.setFont(new Font("Microsoft YaHei", Font.BOLD, 21));
        lblSummary.setBounds(84, 429, 157, 36);
        frame.getContentPane().add(lblSummary);
        
        JLabel lblSummary_1 = new JLabel("Details");
        lblSummary_1.setFont(new Font("Microsoft YaHei", Font.BOLD, 21));
        lblSummary_1.setBounds(750, 110, 157, 36);
        frame.getContentPane().add(lblSummary_1);
        
        // Text Fields
        TextField textField = new TextField();
        textField.setFont(new Font("Microsoft YaHei", Font.BOLD, 18));
        textField.setBounds(319, 110, 315, 36);
        frame.getContentPane().add(textField);
        
        TextField textField_3 = new TextField();
        textField_3.setFont(new Font("Microsoft YaHei", Font.BOLD, 18));
        textField_3.setBounds(319, 347, 315, 36);
        frame.getContentPane().add(textField_3);
        
        TextField textField_4 = new TextField();
        textField_4.setFont(new Font("Microsoft YaHei", Font.BOLD, 18));
        textField_4.setBounds(319, 429, 315, 36);
        frame.getContentPane().add(textField_4);
        
        TextArea textArea = new TextArea();
        textArea.setBounds(750, 162, 459, 316);
        frame.getContentPane().add(textArea);
        
        // Title Label
        JLabel lblOrganiseAEvent = new JLabel("Organise A Event");
        lblOrganiseAEvent.setFont(new Font("Microsoft YaHei", Font.BOLD, 35));
        lblOrganiseAEvent.setBounds(558, 27, 305, 47);
        frame.getContentPane().add(lblOrganiseAEvent);
        
        JButton btnNewButton = new JButton("Create Event");
        btnNewButton.setFont(new Font("Microsoft YaHei", Font.BOLD, 19));
        btnNewButton.setBounds(899, 499, 190, 51);
        btnNewButton.addActionListener(e -> {
            String name = textField.getText();
            String type = (String) comboBox_1.getSelectedItem();
            String eventDate = textField_3.getText();  // Ensure this is in 'YYYY-MM-DD' format
            String teamSize = textField_4.getText();
            String details = textArea.getText();
            String lastDate = textField_3.getText();  // Same for lastDate
            String department = (String) comboBox.getSelectedItem();
            
            // Assuming organiserUserName is already available from the login or session
            String organiserUserName = getCurrentOrganizerUserName();  // Replace this with your actual method to get the username

            createEvent(name, type, organiserUserName, eventDate, teamSize, details, lastDate, department);
        });
        frame.getContentPane().add(btnNewButton);

        // Last Date Field
        JLabel lblLastDate = new JLabel("Last date");
        lblLastDate.setFont(new Font("Microsoft YaHei", Font.BOLD, 21));
        lblLastDate.setBounds(84, 505, 157, 36);
        frame.getContentPane().add(lblLastDate);
        
        TextField lastdatetextfield = new TextField();
        lastdatetextfield.setFont(new Font("Microsoft YaHei", Font.BOLD, 18));
        lastdatetextfield.setBounds(319, 505, 315, 36);
        frame.getContentPane().add(lastdatetextfield);
        
        comboBox = new JComboBox<>(departments);
        comboBox.setFont(new Font("Tahoma", Font.PLAIN, 16));
        comboBox.setBounds(319, 273, 315, 36);
        frame.getContentPane().add(comboBox);
        
        comboBox_1 = new JComboBox<>(eventTypes);
        comboBox_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
        comboBox_1.setBounds(319, 192, 315, 36);
        frame.getContentPane().add(comboBox_1);
        
        // Background Image
        JLabel lblNewLabel = new JLabel("");
        lblNewLabel.setIcon(new ImageIcon("C:\\Users\\HRUTHIK\\Downloads\\EVENT090 (6).jpg"));
        lblNewLabel.setBounds(0, 0, 1287, 652);
        frame.getContentPane().add(lblNewLabel);
    }

    /**
     * Method to handle event creation and redirect to MainOrganiserPage
     */
    private void createEvent(String name, String type, String organiserUserName, String eventDate, String teamSize, String details, String lastDate, String department) {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/event", "root", "harini@05")) {
            // Query to insert event data into the database
            String query = """
                    INSERT INTO fororganiserinfo (fororganiserinfoNAME, fororganiserinfocolTYPE, fororganiserinfocolEventDate, fororganiserinfocolTEAM, fororganiserinfoDepartments, fororganiserinfocolDetails, fororganiserinfocolLastDate, organiserUserName) 
                    VALUES (?, ?, ?, ?, ?, ?, ?, ?);
                    """;
            try (PreparedStatement pst = conn.prepareStatement(query)) {
                pst.setString(1, name);
                pst.setString(2, type);
                pst.setString(3, eventDate);
                pst.setString(4, teamSize);
                pst.setString(5, department);
                pst.setString(6, details);
                pst.setString(7, lastDate);
                pst.setString(8, organiserUserName); // Save the username of the organiser

                int rowsAffected = pst.executeUpdate();
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(null, "Event created successfully!");
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to create event.");
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    /**
     * Method to get the current organizer's username (for session management)
     */
    private String getCurrentOrganizerUserName() {
        // Placeholder method, replace with actual logic for fetching the username from the session or login
        return "sampleOrganizer";  // This should be dynamic
    }
}

