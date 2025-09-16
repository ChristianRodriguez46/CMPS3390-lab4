package views;

import models.Student;

import javax.swing.*;
import java.awt.event.ActionListener;

public class StudentGUI extends JFrame {
    private JPanel panel;
    private JList<Student> studentList;
    private DefaultListModel<Student> studentData;

    private JLabel labelFirstName;
    private JLabel labelStudentId;
    private JLabel labelLastName;

    private JTextField inputFirstName;
    private JTextField inputLastName;
    private JTextField inputStudentId;
    private JPanel studentInput;
    private JPanel studentActions;
    private JButton buttonAddStudent;
    private JButton buttonRemoveStudent;

    public StudentGUI(){
        this.add(panel);
//        setContentPane(panel);
        this.setTitle("Student Program");
        this.setSize(500, 500);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        studentData = new DefaultListModel<>();
        studentList.setModel(studentData);
    }

    public String getFirstName(){
        return inputFirstName.getText();
    }

    public String getLastName(){
        return inputLastName.getText();
    }

    public String getStudentID(){
        return inputStudentId.getText();
    }

    public void addStudent(Student student) {
        studentData.addElement(student);
    }

    public void removeStudent(Student student) {
        studentData.removeElement(student);
    }

    public void clearForm() {
        inputFirstName.setText("");
        inputLastName.setText("");
        inputStudentId.setText("");
    }

    public Student getSelectedStudent(){
        return studentList.getSelectedValue();
    }

    public void setAddStudentListener(ActionListener listener) {
        buttonAddStudent.addActionListener(listener);
    }

    public void setRemoveStudentListener(ActionListener listener) {
        buttonRemoveStudent.addActionListener(listener);
    }

    public void showError(String error) {
        JOptionPane.showMessageDialog(null, error);
    }
}