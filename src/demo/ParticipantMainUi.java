package demo;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import javax.swing.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class ParticipantMainUi extends JFrame {

    private JTable table;
    private JTable table_1;
    private JLabel lblWelcomneParticipantName;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    ParticipantMainUi window = new ParticipantMainUi("sampleUsername", "samplePassword");
                    window.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public ParticipantMainUi(String username, String password) {
        initialize(username, password);
    }

    private void initialize(String username, String password) {
        setForeground(new Color(255, 255, 255));
        setBounds(100, 100, 1290, 690);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        table = new JTable();
        table.setBounds(43, 157, 574, 454);
        getContentPane().add(table);

        table_1 = new JTable();
        table_1.setBounds(890, 157, 376, 454);
        getContentPane().add(table_1);

        JButton btnNewButton = new JButton("View Event");
        btnNewButton.setFont(new Font("Microsoft YaHei", Font.BOLD, 28));
        btnNewButton.setBounds(654, 262, 197, 51);
        getContentPane().add(btnNewButton);

        JButton btnNewButton_1 = new JButton("Register");
        btnNewButton_1.setFont(new Font("Microsoft YaHei", Font.BOLD, 28));
        btnNewButton_1.setBounds(654, 424, 197, 51);
        getContentPane().add(btnNewButton_1);

        JLabel lblNewLabel = new JLabel("Events ");
        lblNewLabel.setForeground(new Color(255, 255, 255));
        lblNewLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 28));
        lblNewLabel.setBounds(43, 112, 113, 34);
        getContentPane().add(lblNewLabel);

        JLabel lblEventsRegistered = new JLabel("Events Registered");
        lblEventsRegistered.setForeground(new Color(255, 255, 255));
        lblEventsRegistered.setFont(new Font("Microsoft YaHei", Font.BOLD, 24));
        lblEventsRegistered.setBounds(890, 105, 226, 51);
        getContentPane().add(lblEventsRegistered);

        lblWelcomneParticipantName = new JLabel("Welcome Participant Name..");
        lblWelcomneParticipantName.setFont(new Font("Microsoft YaHei", Font.BOLD, 42));
        lblWelcomneParticipantName.setBounds(43, 25, 648, 56);
        getContentPane().add(lblWelcomneParticipantName);

        JLabel lblNewLabel_1 = new JLabel("");
        lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\HRUTHIK\\Downloads\\EVENT090 (6).jpg"));
        lblNewLabel_1.setBounds(0, 0, 1292, 653);
        getContentPane().add(lblNewLabel_1);

        fetchParticipantName(username, password);
        fetchEventDetails(username);
    }

    private void fetchParticipantName(String username, String password) {
        String url = "jdbc:mysql://localhost:3306/event";
        String dbUsername = "root";
        String dbPassword = "harini@05"; 

        String sql = "SELECT nparticipantregisternewName FROM nparticipantregisternew WHERE nparticipantregisternewUsername = ? AND nparticipantregisternewPassword = ?";

        try (Connection conn = DriverManager.getConnection(url, dbUsername, dbPassword);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String participantName = rs.getString("nparticipantregisternewName");
                lblWelcomneParticipantName.setText("Welcome " + participantName);
            } else {
                JOptionPane.showMessageDialog(null, "Invalid login credentials.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
        }
    }

    private void fetchEventDetails(String username) {
        String url = "jdbc:mysql://localhost:3306/event";
        String dbUsername = "root";
        String dbPassword = "harini@05"; 

        String eventQuery = "SELECT fororganiserinfoNAME, fororganiserinfoDepartments, fororganiserinfocolTYPE, " +
                            "fororganiserinfocolEventDate, fororganiserinfocolLastDate FROM fororganiserinfo";

        String registeredEventQuery = "SELECT fororganiserinfoNAME, fororganiserinfocolEventDate FROM fororganiserinfo " +
                                      "JOIN nparticipantregisternew ON nparticipantregisternew.nparticipantregisternewUsername = ?";

        try (Connection conn = DriverManager.getConnection(url, dbUsername, dbPassword)) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(eventQuery);

            // Manually populate table model for events
            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("Event Name");
            model.addColumn("Departments");
            model.addColumn("Event Type");
            model.addColumn("Event Date");
            model.addColumn("Last Date");

            while (rs.next()) {
                String eventName = rs.getString("fororganiserinfoNAME");
                String departments = rs.getString("fororganiserinfoDepartments");
                String eventType = rs.getString("fororganiserinfocolTYPE");
                Date eventDate = rs.getDate("fororganiserinfocolEventDate");
                Date lastDate = rs.getDate("fororganiserinfocolLastDate");

                model.addRow(new Object[]{eventName, departments, eventType, eventDate, lastDate});
            }
            table.setModel(model);  // Set the model to the first table

            PreparedStatement pstmt = conn.prepareStatement(registeredEventQuery);
            pstmt.setString(1, username);
            ResultSet registeredEvents = pstmt.executeQuery();

            // Manually populate table model for registered events
            DefaultTableModel registeredModel = new DefaultTableModel();
            registeredModel.addColumn("Event Name");
            registeredModel.addColumn("Event Date");

            while (registeredEvents.next()) {
                String eventName = registeredEvents.getString("fororganiserinfoNAME");
                Date eventDate = registeredEvents.getDate("fororganiserinfocolEventDate");

                registeredModel.addRow(new Object[]{eventName, eventDate});
            }
            table_1.setModel(registeredModel);  // Set the model to the second table

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
        }
    }
}
