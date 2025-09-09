package CodeAlpha_StudentGradeTracker;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Student{
    String name;
    double grade;

    Student(String name,double grade){
        this.name=name;
        this.grade=grade;
    }
}
public class StudentGradeTracker extends JFrame { 

    private JTextField nameField,gradeField;
    private JTextArea reportArea;
    private ArrayList<Student> students=new ArrayList<>();

    public StudentGradeTracker(){
        setTitle("Student Grade Tracker");
        setSize(500,400);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        //panel for input
        JPanel inputPanel=new JPanel(new GridLayout(2,2,5,5));
        inputPanel.add(new JLabel("Student Name:"));
        nameField=new JTextField();
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Student Grade"));
        gradeField=new JTextField();
        inputPanel.add(gradeField);

        //Buttons
        JButton addButton=new JButton("Add Student");
        JButton reportButton=new JButton("Generate Report");
        JButton clearButton=new JButton("Clear report");
        JButton RemoveButton=new JButton("Remove last student");
        

        JPanel buttoPanel=new JPanel();
        buttoPanel.add(addButton);
       buttoPanel.add(reportButton);
        buttoPanel.add(clearButton);
           buttoPanel.add(RemoveButton);


        // Report Area
        reportArea =new JTextArea();
        reportArea.setEditable(false);
        JScrollPane Scrollpane=new JScrollPane(reportArea);

        //Add everything to frame
        setLayout(new BorderLayout(10,10));
        add(inputPanel,BorderLayout.NORTH);
        add(buttoPanel,BorderLayout.CENTER);
        add(Scrollpane,BorderLayout.SOUTH);

        addButton.addActionListener(e ->addStudent());
        reportButton.addActionListener(e -> generateReporter());
        clearButton.addActionListener(e -> reportArea.setText(""));
        RemoveButton.addActionListener(e -> removeLastStudent());
    }
    private void addStudent(){
        String name=nameField.getText().trim();
        String gradeText=gradeField.getText().trim();

        if(name.isEmpty() || gradeText.isEmpty()){
            JOptionPane.showMessageDialog(this,"Please enter both name and grade!");
            return;
        }

        try {
            double grade=Double.parseDouble(gradeText);
            students.add(new Student(name, grade));

            JOptionPane.showMessageDialog(this,"Student Added SUccessfully!");
            nameField.setText("");
            gradeField.setText("");
        } catch (NumberFormatException ex) {
            // handle exception
            JOptionPane.showMessageDialog(this," grade must be a number!");
        }
    }
    private void removeLastStudent(){
     if(students.isEmpty()){
             JOptionPane.showMessageDialog(this,"No students to remove!");
             return;
         }
         students.remove(students.size() -1);

         JOptionPane.showMessageDialog(this,"Last student removed!");
     }

    private void generateReporter(){
        if(students.isEmpty()){

            JOptionPane.showMessageDialog(this,"No students Added yet!");
            return;
        }
        double sum=0;
        double highest=students.get(0).grade;
        double lowest=students.get(0).grade;
        String topStudent=students.get(0).name;
        String lowStudent=students.get(0).name;

        StringBuilder report=new StringBuilder("==== Grade Report====\n");
        for(Student s: students){
            report.append(s.name).append("->").append(s.grade).append("\n");
            sum=sum+s.grade;

            if(s.grade>highest){
                highest=s.grade;
                topStudent=s.name;
            }
            if(s.grade<lowest){
                lowest=s.grade;
                lowStudent=s.name;
            }
        }

        double average=sum/students.size();
        report.append("\nClass Average:").append(String.format("%.2f",average));
         report.append("\nHighest score:").append(highest).append("(").append(topStudent).append(")");
          report.append("\nLowest Score:").append(lowest).append("(").append(lowStudent).append(")");

          reportArea.setText(report.toString());
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(()->{
            new StudentGradeTracker().setVisible(true);
        });
    }

    }
