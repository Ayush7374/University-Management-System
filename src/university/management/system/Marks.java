package university.management.system;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import java.awt.event.*;

public class Marks extends JFrame implements ActionListener {
    String rollno;
    JButton cancel;
    
    Marks(String rollno){
        this.rollno=rollno;
        
        setSize(500,600);
        setLocation(400,100);
        setLayout(null);
        
        getContentPane().setBackground(Color.WHITE);
        
        JLabel heading=new JLabel("Delhi Technical University");
        heading.setBounds(100,20,300,30);
        heading.setFont(new Font("Tahoma",Font.BOLD,22));
        add(heading);
        
        JLabel subheading=new JLabel("Result of Examination 2025");
        subheading.setBounds(120,60,300,20);
        subheading.setFont(new Font("Ubuntu",Font.BOLD,18));
        add(subheading);
        
        JLabel lblrollno=new JLabel("Roll Number "+rollno);
        lblrollno.setBounds(60,110,300,20);
        lblrollno.setFont(new Font("Ubuntu",Font.PLAIN,18));
        add(lblrollno);
        
        JLabel lblsemester=new JLabel("Semester");
        lblsemester.setBounds(60,140,300,20);
        lblsemester.setFont(new Font("Ubuntu",Font.PLAIN,18));
        add(lblsemester);
        
        JLabel sub1=new JLabel();
        sub1.setBounds(100,200,300,20);
        sub1.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(sub1);
        
        JLabel sub2=new JLabel();
        sub2.setBounds(100,230,300,20);
        sub2.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(sub2);
        
        JLabel sub3=new JLabel();
        sub3.setBounds(100,260,300,20);
        sub3.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(sub3);
        
        JLabel sub4=new JLabel();
        sub4.setBounds(100,290,300,20);
        sub4.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(sub4);
        
        JLabel sub5=new JLabel();
        sub5.setBounds(100,320,300,20);
        sub5.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(sub5);
        
        JLabel marks1 = new JLabel();
        marks1.setBounds(300,200,300,20);
        marks1.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(marks1);
        
        JLabel marks2 = new JLabel();
        marks2.setBounds(300,230,300,20);
        marks2.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(marks2);
        
        JLabel marks3 = new JLabel();
        marks3.setBounds(300,260,300,20);
        marks3.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(marks3);
        
        JLabel marks4 = new JLabel();
        marks4.setBounds(300,290,300,20);
        marks4.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(marks4);
        
        JLabel marks5 = new JLabel();
        marks5.setBounds(300,320,300,20);
        marks5.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(marks5);
        
        
        
        try{
            Conn c = new Conn();
            ResultSet rs1 = c.s.executeQuery("select * from subject where rollno='"+rollno+"'");
            while(rs1.next()){
                sub1.setText(rs1.getString("subject1"));
                sub2.setText(rs1.getString("subject2"));
                sub3.setText(rs1.getString("subject3"));
                sub4.setText(rs1.getString("subject4"));
                sub5.setText(rs1.getString("subject5")); 
            }
            ResultSet rs2 = c.s.executeQuery("select * from marks where rollno='"+rollno+"'");
            while(rs2.next()){
                marks1.setText(rs2.getString("marks1"));
                marks2.setText(rs2.getString("marks2"));
                marks3.setText(rs2.getString("marks3"));
                marks4.setText(rs2.getString("marks4"));
                marks5.setText(rs2.getString("marks5"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        cancel= new JButton("Back");
        cancel.setBounds(250,450,150,30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Ubuntu",Font.BOLD,18)); 
        add(cancel);
            
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
    }
    
    public static void main(String[] args){
        new Marks("");
    }
}
