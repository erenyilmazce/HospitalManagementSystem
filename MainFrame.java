import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class MainFrame extends JFrame {

    private JTextField patientNameField, patientSurnameField, patientAgeField, patientGenderField, patientPhoneField;
    private JTextField doctorNameField, doctorSurnameField, doctorDepartmentField, doctorPhoneField;
    private JTextField appointmentPatientField, appointmentDoctorField, appointmentDateField, appointmentTimeField;

    private JTable patientTable, doctorTable, appointmentTable;

    private int selectedPatientId = -1;
    private int selectedDoctorId = -1;
    private int selectedAppointmentId = -1;

    public MainFrame() {
        setTitle("Hospital Management System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.add("Patients", createPatientsPanel());
        tabbedPane.add("Doctors", createDoctorsPanel());
        tabbedPane.add("Appointments", createAppointmentsPanel());

        add(tabbedPane);
    }

    private JPanel createPatientsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 10));

        patientNameField = new JTextField();
        patientSurnameField = new JTextField();
        patientAgeField = new JTextField();
        patientGenderField = new JTextField();
        patientPhoneField = new JTextField();

        formPanel.add(new JLabel("Name"));
        formPanel.add(patientNameField);
        formPanel.add(new JLabel("Surname"));
        formPanel.add(patientSurnameField);
        formPanel.add(new JLabel("Age"));
        formPanel.add(patientAgeField);
        formPanel.add(new JLabel("Gender"));
        formPanel.add(patientGenderField);
        formPanel.add(new JLabel("Phone"));
        formPanel.add(patientPhoneField);

        JButton addButton = new JButton("Add Patient");
        JButton updateButton = new JButton("Update Patient");
        JButton deleteButton = new JButton("Delete Patient");
        JButton clearButton = new JButton("Clear");

        formPanel.add(addButton);
        formPanel.add(updateButton);
        formPanel.add(deleteButton);
        formPanel.add(clearButton);

        patientTable = new JTable();

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(patientTable), BorderLayout.CENTER);

        addButton.addActionListener(e -> addPatient());
        updateButton.addActionListener(e -> updatePatient());
        deleteButton.addActionListener(e -> deletePatient());
        clearButton.addActionListener(e -> clearPatientFields());

        patientTable.getSelectionModel().addListSelectionListener(e -> {
            int row = patientTable.getSelectedRow();

            if (row != -1) {
                selectedPatientId = Integer.parseInt(patientTable.getValueAt(row, 0).toString());
                patientNameField.setText(patientTable.getValueAt(row, 1).toString());
                patientSurnameField.setText(patientTable.getValueAt(row, 2).toString());
                patientAgeField.setText(patientTable.getValueAt(row, 3).toString());
                patientGenderField.setText(patientTable.getValueAt(row, 4).toString());
                patientPhoneField.setText(patientTable.getValueAt(row, 5).toString());
            }
        });

        loadPatients();
        return panel;
    }

    private JPanel createDoctorsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));

        doctorNameField = new JTextField();
        doctorSurnameField = new JTextField();
        doctorDepartmentField = new JTextField();
        doctorPhoneField = new JTextField();

        formPanel.add(new JLabel("Name"));
        formPanel.add(doctorNameField);
        formPanel.add(new JLabel("Surname"));
        formPanel.add(doctorSurnameField);
        formPanel.add(new JLabel("Department"));
        formPanel.add(doctorDepartmentField);
        formPanel.add(new JLabel("Phone"));
        formPanel.add(doctorPhoneField);

        JButton addButton = new JButton("Add Doctor");
        JButton updateButton = new JButton("Update Doctor");
        JButton deleteButton = new JButton("Delete Doctor");
        JButton clearButton = new JButton("Clear");

        formPanel.add(addButton);
        formPanel.add(updateButton);
        formPanel.add(deleteButton);
        formPanel.add(clearButton);

        doctorTable = new JTable();

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(doctorTable), BorderLayout.CENTER);

        addButton.addActionListener(e -> addDoctor());
        updateButton.addActionListener(e -> updateDoctor());
        deleteButton.addActionListener(e -> deleteDoctor());
        clearButton.addActionListener(e -> clearDoctorFields());

        doctorTable.getSelectionModel().addListSelectionListener(e -> {
            int row = doctorTable.getSelectedRow();

            if (row != -1) {
                selectedDoctorId = Integer.parseInt(doctorTable.getValueAt(row, 0).toString());
                doctorNameField.setText(doctorTable.getValueAt(row, 1).toString());
                doctorSurnameField.setText(doctorTable.getValueAt(row, 2).toString());
                doctorDepartmentField.setText(doctorTable.getValueAt(row, 3).toString());
                doctorPhoneField.setText(doctorTable.getValueAt(row, 4).toString());
            }
        });

        loadDoctors();
        return panel;
    }

    private JPanel createAppointmentsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));

        appointmentPatientField = new JTextField();
        appointmentDoctorField = new JTextField();
        appointmentDateField = new JTextField();
        appointmentTimeField = new JTextField();

        formPanel.add(new JLabel("Patient Name"));
        formPanel.add(appointmentPatientField);
        formPanel.add(new JLabel("Doctor Name"));
        formPanel.add(appointmentDoctorField);
        formPanel.add(new JLabel("Date"));
        formPanel.add(appointmentDateField);
        formPanel.add(new JLabel("Time"));
        formPanel.add(appointmentTimeField);

        JButton addButton = new JButton("Add Appointment");
        JButton updateButton = new JButton("Update Appointment");
        JButton deleteButton = new JButton("Delete Appointment");
        JButton clearButton = new JButton("Clear");

        formPanel.add(addButton);
        formPanel.add(updateButton);
        formPanel.add(deleteButton);
        formPanel.add(clearButton);

        appointmentTable = new JTable();

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(appointmentTable), BorderLayout.CENTER);

        addButton.addActionListener(e -> addAppointment());
        updateButton.addActionListener(e -> updateAppointment());
        deleteButton.addActionListener(e -> deleteAppointment());
        clearButton.addActionListener(e -> clearAppointmentFields());

        appointmentTable.getSelectionModel().addListSelectionListener(e -> {
            int row = appointmentTable.getSelectedRow();

            if (row != -1) {
                selectedAppointmentId = Integer.parseInt(appointmentTable.getValueAt(row, 0).toString());
                appointmentPatientField.setText(appointmentTable.getValueAt(row, 1).toString());
                appointmentDoctorField.setText(appointmentTable.getValueAt(row, 2).toString());
                appointmentDateField.setText(appointmentTable.getValueAt(row, 3).toString());
                appointmentTimeField.setText(appointmentTable.getValueAt(row, 4).toString());
            }
        });

        loadAppointments();
        return panel;
    }

    private void addPatient() {
        String sql = "INSERT INTO patients(name,surname,age,gender,phone) VALUES(?,?,?,?,?)";

        try {
            Connection conn = DBConnection.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, patientNameField.getText());
            pstmt.setString(2, patientSurnameField.getText());
            pstmt.setInt(3, Integer.parseInt(patientAgeField.getText()));
            pstmt.setString(4, patientGenderField.getText());
            pstmt.setString(5, patientPhoneField.getText());

            pstmt.executeUpdate();
            conn.close();

            JOptionPane.showMessageDialog(this, "Patient added successfully.");
            clearPatientFields();
            loadPatients();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Patient Error: " + e.getMessage());
        }
    }

    private void updatePatient() {
        if (selectedPatientId == -1) {
            JOptionPane.showMessageDialog(this, "Select a patient first.");
            return;
        }

        String sql = "UPDATE patients SET name=?, surname=?, age=?, gender=?, phone=? WHERE id=?";

        try {
            Connection conn = DBConnection.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, patientNameField.getText());
            pstmt.setString(2, patientSurnameField.getText());
            pstmt.setInt(3, Integer.parseInt(patientAgeField.getText()));
            pstmt.setString(4, patientGenderField.getText());
            pstmt.setString(5, patientPhoneField.getText());
            pstmt.setInt(6, selectedPatientId);

            pstmt.executeUpdate();
            conn.close();

            JOptionPane.showMessageDialog(this, "Patient updated successfully.");
            clearPatientFields();
            loadPatients();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Update Patient Error: " + e.getMessage());
        }
    }

    private void deletePatient() {
        if (selectedPatientId == -1) {
            JOptionPane.showMessageDialog(this, "Select a patient first.");
            return;
        }

        String sql = "DELETE FROM patients WHERE id=?";

        try {
            Connection conn = DBConnection.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setInt(1, selectedPatientId);
            pstmt.executeUpdate();
            conn.close();

            JOptionPane.showMessageDialog(this, "Patient deleted successfully.");
            clearPatientFields();
            loadPatients();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Delete Patient Error: " + e.getMessage());
        }
    }

    private void addDoctor() {
        String sql = "INSERT INTO doctors(name,surname,department,phone) VALUES(?,?,?,?)";

        try {
            Connection conn = DBConnection.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, doctorNameField.getText());
            pstmt.setString(2, doctorSurnameField.getText());
            pstmt.setString(3, doctorDepartmentField.getText());
            pstmt.setString(4, doctorPhoneField.getText());

            pstmt.executeUpdate();
            conn.close();

            JOptionPane.showMessageDialog(this, "Doctor added successfully.");
            clearDoctorFields();
            loadDoctors();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Doctor Error: " + e.getMessage());
        }
    }

    private void updateDoctor() {
        if (selectedDoctorId == -1) {
            JOptionPane.showMessageDialog(this, "Select a doctor first.");
            return;
        }

        String sql = "UPDATE doctors SET name=?, surname=?, department=?, phone=? WHERE id=?";

        try {
            Connection conn = DBConnection.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, doctorNameField.getText());
            pstmt.setString(2, doctorSurnameField.getText());
            pstmt.setString(3, doctorDepartmentField.getText());
            pstmt.setString(4, doctorPhoneField.getText());
            pstmt.setInt(5, selectedDoctorId);

            pstmt.executeUpdate();
            conn.close();

            JOptionPane.showMessageDialog(this, "Doctor updated successfully.");
            clearDoctorFields();
            loadDoctors();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Update Doctor Error: " + e.getMessage());
        }
    }

    private void deleteDoctor() {
        if (selectedDoctorId == -1) {
            JOptionPane.showMessageDialog(this, "Select a doctor first.");
            return;
        }

        String sql = "DELETE FROM doctors WHERE id=?";

        try {
            Connection conn = DBConnection.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setInt(1, selectedDoctorId);
            pstmt.executeUpdate();
            conn.close();

            JOptionPane.showMessageDialog(this, "Doctor deleted successfully.");
            clearDoctorFields();
            loadDoctors();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Delete Doctor Error: " + e.getMessage());
        }
    }

    private void addAppointment() {
        String sql = "INSERT INTO appointments(patient_name,doctor_name,appointment_date,appointment_time) VALUES(?,?,?,?)";

        try {
            Connection conn = DBConnection.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, appointmentPatientField.getText());
            pstmt.setString(2, appointmentDoctorField.getText());
            pstmt.setString(3, appointmentDateField.getText());
            pstmt.setString(4, appointmentTimeField.getText());

            pstmt.executeUpdate();
            conn.close();

            JOptionPane.showMessageDialog(this, "Appointment added successfully.");
            clearAppointmentFields();
            loadAppointments();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Appointment Error: " + e.getMessage());
        }
    }

    private void updateAppointment() {
        if (selectedAppointmentId == -1) {
            JOptionPane.showMessageDialog(this, "Select an appointment first.");
            return;
        }

        String sql = "UPDATE appointments SET patient_name=?, doctor_name=?, appointment_date=?, appointment_time=? WHERE id=?";

        try {
            Connection conn = DBConnection.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, appointmentPatientField.getText());
            pstmt.setString(2, appointmentDoctorField.getText());
            pstmt.setString(3, appointmentDateField.getText());
            pstmt.setString(4, appointmentTimeField.getText());
            pstmt.setInt(5, selectedAppointmentId);

            pstmt.executeUpdate();
            conn.close();

            JOptionPane.showMessageDialog(this, "Appointment updated successfully.");
            clearAppointmentFields();
            loadAppointments();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Update Appointment Error: " + e.getMessage());
        }
    }

    private void deleteAppointment() {
        if (selectedAppointmentId == -1) {
            JOptionPane.showMessageDialog(this, "Select an appointment first.");
            return;
        }

        String sql = "DELETE FROM appointments WHERE id=?";

        try {
            Connection conn = DBConnection.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setInt(1, selectedAppointmentId);
            pstmt.executeUpdate();
            conn.close();

            JOptionPane.showMessageDialog(this, "Appointment deleted successfully.");
            clearAppointmentFields();
            loadAppointments();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Delete Appointment Error: " + e.getMessage());
        }
    }

    private void loadPatients() {
        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Surname");
        model.addColumn("Age");
        model.addColumn("Gender");
        model.addColumn("Phone");

        try {
            Connection conn = DBConnection.connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM patients");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("surname"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("phone")
                });
            }

            patientTable.setModel(model);
            conn.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Load Patient Error: " + e.getMessage());
        }
    }

    private void loadDoctors() {
        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Surname");
        model.addColumn("Department");
        model.addColumn("Phone");

        try {
            Connection conn = DBConnection.connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM doctors");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("surname"),
                        rs.getString("department"),
                        rs.getString("phone")
                });
            }

            doctorTable.setModel(model);
            conn.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Load Doctor Error: " + e.getMessage());
        }
    }

    private void loadAppointments() {
        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Patient Name");
        model.addColumn("Doctor Name");
        model.addColumn("Date");
        model.addColumn("Time");

        try {
            Connection conn = DBConnection.connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM appointments");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("patient_name"),
                        rs.getString("doctor_name"),
                        rs.getString("appointment_date"),
                        rs.getString("appointment_time")
                });
            }

            appointmentTable.setModel(model);
            conn.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Load Appointment Error: " + e.getMessage());
        }
    }

    private void clearPatientFields() {
        patientNameField.setText("");
        patientSurnameField.setText("");
        patientAgeField.setText("");
        patientGenderField.setText("");
        patientPhoneField.setText("");
        selectedPatientId = -1;
    }

    private void clearDoctorFields() {
        doctorNameField.setText("");
        doctorSurnameField.setText("");
        doctorDepartmentField.setText("");
        doctorPhoneField.setText("");
        selectedDoctorId = -1;
    }

    private void clearAppointmentFields() {
        appointmentPatientField.setText("");
        appointmentDoctorField.setText("");
        appointmentDateField.setText("");
        appointmentTimeField.setText("");
        selectedAppointmentId = -1;
    }
}