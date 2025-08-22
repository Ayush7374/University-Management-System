
package university.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Project extends JFrame implements ActionListener {
    Project(){
        setSize(1370,700);
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/third.jpg"));
        Image i2=i1.getImage().getScaledInstance(1350,650,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        add(image);
        
        JMenuBar mb= new JMenuBar();
        JMenu newInformation=new JMenu("New Information");
        newInformation.setForeground(Color.MAGENTA);
         mb.add(newInformation);
        
        JMenuItem facultyInfo=new JMenuItem("New Faculty Information");
        facultyInfo.setBackground(Color.WHITE);
        facultyInfo.addActionListener(this);
        newInformation.add(facultyInfo);
        
        JMenuItem studentInfo=new JMenuItem("New Student Information");
        studentInfo.setBackground(Color.WHITE);
        studentInfo.addActionListener(this);
        newInformation.add(studentInfo);
        
        JMenu details=new JMenu("View Details");
        details.setForeground(Color.BLUE);
        mb.add(details);
        
        JMenuItem facultydetails= new JMenuItem("View Faculty Details");
        facultydetails.setBackground(Color.WHITE);
        facultydetails.addActionListener(this);
        details.add(facultydetails);
        
        JMenuItem studentdetails=new JMenuItem("View Student Details");
        studentdetails.setBackground(Color.WHITE);
        studentdetails.addActionListener(this);
        details.add(studentdetails);
        
        JMenu leave=new JMenu("Apply Leave");
        leave.setForeground(Color.RED);
        mb.add(leave);
        
        JMenuItem facultyleave =new JMenuItem("Faculty Leave");
        facultyleave.setBackground(Color.WHITE);
        facultyleave.addActionListener(this);
        leave.add(facultyleave);
        
        JMenuItem studentleave=new JMenuItem("Student Leave");
        studentleave.setBackground(Color.WHITE);
        studentleave.addActionListener(this);
        leave.add(studentleave);
        
        JMenu leavedetails=new JMenu("Leave Details");
        leavedetails.setForeground(Color.BLUE);
        mb.add(leavedetails);
        
        JMenuItem facultyleavedetails = new JMenuItem("Faculty Leave Details");
        facultyleavedetails.setBackground(Color.WHITE);
        facultyleavedetails.addActionListener(this);
        leavedetails.add(facultyleavedetails);
        
        JMenuItem studentleavedetails= new JMenuItem("Student Leave Details");
        studentleavedetails.setBackground(Color.WHITE);
        studentleavedetails.addActionListener(this);
        leavedetails.add(studentleavedetails);
        
        
                
        JMenu examination=new JMenu("Examination");
        examination.setForeground(Color.red);
        mb.add(examination);
        
        JMenuItem examdetails=new JMenuItem("Examination Result");
        examdetails.setBackground(Color.WHITE);
        examdetails.addActionListener(this);
        examination.add(examdetails);
        
        JMenuItem entermarks= new JMenuItem("Enter Marks");
        entermarks.setBackground(Color.WHITE);
        entermarks.addActionListener(this);
        examination.add(entermarks);
        
        
        
        JMenu updatedetails= new JMenu("Update Details");
        updatedetails.setForeground(Color.MAGENTA);
        mb.add(updatedetails);
        
        JMenuItem updatefacultyinfo=new JMenuItem("Update Faculty Information");
        updatefacultyinfo.setBackground(Color.WHITE);
        updatedetails.add(updatefacultyinfo);
        
        JMenuItem updatestudentinfo= new JMenuItem("Update Student Information");
        updatestudentinfo.setBackground(Color.WHITE);
        updatedetails.add(updatestudentinfo);
        
       
        JMenu feedetails= new JMenu("Fee Details");
        feedetails.setForeground(Color.BLUE);
        mb.add(feedetails);
        
        JMenuItem feestructure=new JMenuItem("Fee Structure");
        feestructure.setBackground(Color.WHITE);
        feestructure.addActionListener(this);
        feedetails.add(feestructure);
        
        JMenuItem feeform= new JMenuItem("Student Fee Form");
        feeform.setBackground(Color.WHITE);
        feeform.addActionListener(this);
        feedetails.add(feeform);
        
        
        JMenu utility= new JMenu("Utility");
        utility.setForeground(Color.RED);
        mb.add(utility);
        
        JMenuItem notepad=new JMenuItem("Notepad");
        notepad.setBackground(Color.WHITE);
        utility.add(notepad);
        notepad.addActionListener(this);
        
        JMenuItem calc= new JMenuItem("Calculator");
        calc.setBackground(Color.WHITE);
        calc.addActionListener(this);
        utility.add(calc);
        
        JMenu about= new JMenu("About");
        about.setForeground(Color.BLUE);
        mb.add(about);
        
        JMenuItem ab=new JMenuItem("About");
        ab.setBackground(Color.WHITE);
        ab.addActionListener(this);
        about.add(ab);
        
        JMenu exit= new JMenu("Exit");
        exit.setForeground(Color.ORANGE);
        mb.add(exit);
        
        JMenuItem ex=new JMenuItem("Exit");
        ex.setBackground(Color.WHITE);
        ex.addActionListener(this);
        exit.add(ex);
        
        
        
        setJMenuBar(mb);
        
        
        setVisible(true);
    }
    
    @Override
    
    public void actionPerformed(ActionEvent ae){
        
       String msg= ae.getActionCommand();
       
       if(msg.equals("Exit")){
           setVisible(false);
       }
       else if(msg.equals("Calculator")){
           try{
               Runtime.getRuntime().exec("calc.exe");
               
           }catch(Exception e){
               
           }
       }
        else if(msg.equals("Notepad")){
           try{
               Runtime.getRuntime().exec("notepad.exe");
               
           }catch(Exception e){
               e.printStackTrace();
           }
       }else if(msg.equals("New Faculty Information")){
           new AddTeacher();
       }
       else if(msg.equals("New Student Information")){
           new AddStudent();
       }
       else if(msg.equals("View Student Details")){
           new StudentDetails();
       }
       else if(msg.equals("View Faculty Details")){
           new TeacherDetails();
       }
       else if(msg.equals("Faculty Leave")){
           new TeacherLeave();
       }
       else if(msg.equals("Student Leave")){
           new StudentLeave();
       }
       else if(msg.equals("Student Leave Details")){
           new StudentLeaveDetails();
       }
       else if(msg.equals("Faculty Leave Details")){
           new TeacherLeaveDetails();
       }
       else if(msg.equals("Enter Marks")){
           new EnterMarks();
       }
       else if(msg.equals("Examination Result")){
           new ExaminationDetails();
       }
       else if(msg.equals("Fee Structure")){
           new FeeStructure();
       }
       else if(msg.equals("About")){
           new About();
       }
       else if(msg.equals("Student Fee Form")){
           new StudentFeeForm();
       }
    }
    public static void main(String[] args){
        new Project();
    }

    
}
