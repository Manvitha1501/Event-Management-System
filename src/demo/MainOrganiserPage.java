package demo;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class MainOrganiserPage {

    public JFrame frame;
    private String organiserName;

    // Database credentials
    private static final String DB_URL = "jdbc:mysql://localhost:3306/event";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "harini@05";

    // Constructor accepting organiser name
    public MainOrganiserPage(String organiserName) {
        this.organiserName = organiserName;
        initialize();
    }

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                // Pass the organiser name as a parameter
                String organiserName = "Harini"; // Replace with dynamic input or login-based logic
                MainOrganiserPage window = new MainOrganiserPage(organiserName);
                window.getFrame().setVisible(true); // Access the frame using the getter method
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {
        frame = new JFrame();
        frame.setBounds(100, 100, 1290, 690);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(55, 169, 824, 426);
        frame.getContentPane().add(scrollPane);

        // Create a JTable to display events
        JTable table = new JTable();
        scrollPane.setViewportView(table);

        // Fetch and display events organized by the given organiser
        loadOrganiserEvents(table);

        JButton btnCreateEvent = new JButton("Create Event");
        btnCreateEvent.setBounds(969, 169, 223, 58);
        btnCreateEvent.addActionListener(e -> ORGANISERUIdesign.main(null)); // Pass to the create event page
        btnCreateEvent.setFont(new Font("Microsoft YaHei", Font.BOLD, 26));
        frame.getContentPane().add(btnCreateEvent);

        JButton btnModifyEvent = new JButton("Modify Event");
        btnModifyEvent.setBounds(969, 356, 223, 58);
        btnModifyEvent.setFont(new Font("Microsoft YaHei", Font.BOLD, 26));
        btnModifyEvent.addActionListener(e -> modifyEvent(table));
        frame.getContentPane().add(btnModifyEvent);

        JButton btnDeleteEvent = new JButton("Delete Event");
        btnDeleteEvent.setBounds(969, 537, 223, 58);
        btnDeleteEvent.setFont(new Font("Microsoft YaHei", Font.BOLD, 26));
        btnDeleteEvent.addActionListener(e -> deleteEvent(table));
        frame.getContentPane().add(btnDeleteEvent);

        JLabel lblEventsOrganised = new JLabel("Events Organised");
        lblEventsOrganised.setBounds(55, 114, 254, 38);
        lblEventsOrganised.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 25));
        frame.getContentPane().add(lblEventsOrganised);

        JLabel lblWelcome = new JLabel();
        lblWelcome.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 35));
        lblWelcome.setBounds(55, 36, 600, 45); // Adjust the width to accommodate dynamic content
        frame.getContentPane().add(lblWelcome);

        // Fetch and display organiser's name dynamically
        String organiserFullName = fetchOrganiserName();
        lblWelcome.setText("Welcome " + organiserFullName);

        JLabel lblBackground = new JLabel("");
        lblBackground.setIcon(new ImageIcon("C:\\Users\\HRUTHIK\\Downloads\\EVENT090 (6).jpg"));
        lblBackground.setBounds(0, 0, 1290, 653);
        frame.getContentPane().add(lblBackground);
    }

    // Getter method for frame
    public JFrame getFrame() {
        return frame;
    }

    // Method to fetch organiser's name from the database
    private String fetchOrganiserName() {
        String organiserFullName = "Organiser"; // Default in case of an error

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD)) {
            String query = "SELECT organisername FROM organisercredentials WHERE organisername = ?";
            try (PreparedStatement pst = conn.prepareStatement(query)) {
                pst.setString(1, organiserName); // Use the organiserName passed to the constructor
                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    organiserFullName = rs.getString("organisername");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return organiserFullName;
    }

    // Method to load events organized by the given organiser name
    private void loadOrganiserEvents(JTable table) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Event Name");
        model.addColumn("Event Date");
        model.addColumn("Team Size");
        model.addColumn("Last Date");
        model.addColumn("Departments");
        model.addColumn("Users Registered");

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD)) {
            String query = """
                    SELECT o.event_name, o.event_date, o.team_size, o.last_date, o.event_details, 
                           o.departments, COUNT(p.newParticipantSno) AS registered_users
                    FROM organiser_info o
                    LEFT JOIN participantregister p ON o.event_id = p.event_id
                    WHERE o.organiser_name = ?
                    GROUP BY o.event_id;
                    """;
            try (PreparedStatement pst = conn.prepareStatement(query)) {
                pst.setString(1, organiserName);
                ResultSet rs = pst.executeQuery();

                while (rs.next()) {
                    model.addRow(new Object[] {
                        rs.getString("event_name"),
                        rs.getString("event_date"),
                        rs.getString("team_size"),
                        rs.getString("last_date"),
                        rs.getString("departments"),
                        rs.getInt("registered_users") // Count of registered users from participantregister table
                    });
                }
                table.setModel(model);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Method to handle modify event
    private void modifyEvent(JTable table) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            String eventName = table.getValueAt(selectedRow, 0).toString();
            // Open a new window or dialog to modify event details
            JOptionPane.showMessageDialog(frame, "Modify event: " + eventName);
            // Additional modification logic can be added here (e.g., update event in DB)
        } else {
            JOptionPane.showMessageDialog(frame, "Please select an event to modify.");
        }
    }

    // Method to handle delete event
    private void deleteEvent(JTable table) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            String eventName = table.getValueAt(selectedRow, 0).toString();
            int confirmation = JOptionPane.showConfirmDialog(frame, "Are you sure you want to delete event: " + eventName + "?", "Delete Event", JOptionPane.YES_NO_OPTION);
            if (confirmation == JOptionPane.YES_OPTION) {
                try (Connection conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD)) {
                    // First, delete associated participants if necessary
                    String deleteParticipantsQuery = "DELETE FROM participantregister WHERE event_id = (SELECT event_id FROM organiser_info WHERE event_name = ? AND organiser_name = ?)";
                    try (PreparedStatement pst1 = conn.prepareStatement(deleteParticipantsQuery)) {
                        pst1.setString(1, eventName);
                        pst1.setString(2, organiserName);
                        pst1.executeUpdate();
                    }

                    // Then, delete the event
                    String deleteEventQuery = "DELETE FROM organiser_info WHERE event_name = ? AND organiser_name = ?";
                    try (PreparedStatement pst2 = conn.prepareStatement(deleteEventQuery)) {
                        pst2.setString(1, eventName);
                        pst2.setString(2, organiserName);
                        int rowsAffected = pst2.executeUpdate();
                        if (rowsAffected > 0) {
                            JOptionPane.showMessageDialog(frame, "Event deleted successfully.");
                            loadOrganiserEvents(table);
                        } else {
                            JOptionPane.showMessageDialog(frame, "Failed to delete event.");
                        }
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        } else {
            JOptionPane.showMessageDialog(frame, "Please select an event to delete.");
        }
    }
}
