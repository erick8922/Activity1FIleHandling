
package GUI;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;


public class StudentInfo extends javax.swing.JPanel {

    private DefaultTableModel model;

    public StudentInfo() {
        initComponent();
        initTable(); // initialize table model
        loadStudentsFromFile(); // load existing data on startup
        //setBackground(new java.awt.Color(0, 255, 0)); // GREEN
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        StudentID = new javax.swing.JLabel();
        name = new javax.swing.JLabel();
        age = new javax.swing.JLabel();
        grade = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        StudentID.setText("Student ID");
        add(StudentID, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, -1, -1));

        name.setText("Name");
        add(name, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 28, -1, -1));

        age.setText("Age");
        add(age, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 50, -1, -1));

        grade.setText("Grade");
        add(grade, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 72, -1, -1));

        jButton1.setText("ADD");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(322, 100, -1, -1));

        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 10, 264, 16));

        jTextField2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField2ActionPerformed(evt);
            }
        });
        add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 30, 264, 16));
        add(jTextField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 50, 264, 16));
        add(jTextField4, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 72, 264, 16));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID Number", "Name", "Age", "Grade"
            }
        ));
        jScrollPane1.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setHeaderValue("ID Number");
            jTable1.getColumnModel().getColumn(1).setHeaderValue("Name");
            jTable1.getColumnModel().getColumn(2).setHeaderValue("Age");
            jTable1.getColumnModel().getColumn(3).setHeaderValue("Grade");
        }

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 137, 380, 320));
    }// </editor-fold>//GEN-END:initComponents

    private void initComponent() {

        StudentID = new javax.swing.JLabel();
        name = new javax.swing.JLabel();
        age = new javax.swing.JLabel();
        grade = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        StudentID.setText("Student ID");
        add(StudentID, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, -1, -1));

        name.setText("Name");
        add(name, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 28, -1, -1));

        age.setText("Age");
        add(age, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 50, -1, -1));

        grade.setText("Grade");
        add(grade, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 72, -1, -1));

        jButton1.setText("ADD");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(322, 100, -1, -1));

        add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 10, 264, -1));
        add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 28, 264, -1));
        add(jTextField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 50, 264, -1));
        add(jTextField4, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 72, 264, -1));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "Student ID", "Name", "Age", "Grade"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 137, 380, 320));
    }
    // </editor-fold> 
    
    private void initTable() {
        model = (DefaultTableModel) jTable1.getModel();
    }
    
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
    String id = jTextField1.getText().trim();
        String name = jTextField2.getText().trim();
        String age = jTextField3.getText().trim();
        String grade = jTextField4.getText().trim();

        // 1 - Check empty fields
        if (id.isEmpty() || name.isEmpty() || age.isEmpty() || grade.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields must be filled!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 2 - Student ID must be numeric
         if (!id.matches("\\d{4}-\\d{4}")) {
            JOptionPane.showMessageDialog(this, "Student ID must be in format YYYY-1234!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 3 - Age must be numeric & realistic
        if (!age.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "Age must be Integer!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int ageValue = Integer.parseInt(age);
        if (ageValue < 1 || ageValue > 100) {
            JOptionPane.showMessageDialog(this, "Age must be 1-100.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 4 - Grade must be a valid number w/ decimal allowed
        if (!grade.matches("\\d+(\\.\\d+)?")) {
            JOptionPane.showMessageDialog(this, "Grade must be a number or decimal!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double gradeValue = Double.parseDouble(grade);
        if (gradeValue < 0 || gradeValue > 100) {
            JOptionPane.showMessageDialog(this, "Grade must be 0-100.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

       // 5 - If valid, add data to table
        model.addRow(new Object[]{id, name, age, grade});

        // 6 - Clear inputs
        jTextField1.setText("");
        jTextField2.setText("");
        jTextField3.setText("");
        jTextField4.setText("");

        // ✅ SAVE sa file
        saveStudentToFile(id, name, age, grade);

        JOptionPane.showMessageDialog(this, "Student Added Successfully!");
    }//GEN-LAST:event_jButton1ActionPerformed

        private void saveStudentToFile(String id, String name, String age, String grade) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter("C:\\Users\\LENOVO\\Documents\\NetBeansProjects\\Activitty\\src\\GUI\\students.txt", true))) {
        writer.write("Student ID: " + id);
        writer.newLine();
        writer.write("Name: " + name);
        writer.newLine();
        writer.write("Age: " + age);
        writer.newLine();
        writer.write("Grades: " + grade);
        writer.newLine();
        writer.write("-------------------------"); // separator line
        writer.newLine();
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error saving to file: " + e.getMessage());
    }
}

        
     private void loadStudentsFromFile() {
        java.io.File file = new java.io.File("C:\\Users\\LENOVO\\Documents\\NetBeansProjects\\Activitty\\src\\GUI\\students.txt");

        if(!file.exists()) return;

        model.setRowCount(0); // clear all rows

        try (java.util.Scanner sc = new java.util.Scanner(file)) {
            while (sc.hasNextLine()) {

                String line = sc.nextLine();

                if(line.startsWith("Student ID:")) {
                    String stuID = line.replace("Student ID:", "").trim();
                    String stuName = sc.nextLine().replace("Name:", "").trim();
                    String stuAge = sc.nextLine().replace("Age:", "").trim();
                    String stuGrade = sc.nextLine().replace("Grades:", "").trim();

                    // Skip separator line
                    if (sc.hasNextLine()) sc.nextLine();

                    model.addRow(new Object[]{stuID, stuName, stuAge, stuGrade});
                }
            }
        } catch (java.io.FileNotFoundException e) {
            e.printStackTrace();
        }
    }
     
    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel StudentID;
    private javax.swing.JLabel age;
    private javax.swing.JLabel grade;
    private javax.swing.JButton jButton1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JLabel name;
    // End of variables declaration//GEN-END:variables
}
