package university.management.system;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;

public class StudentLeave extends JFrame implements ActionListener {
    Choice crollno,ctime;
    JDateChooser dcdate;
    JButton submit,cancel;
    
    StudentLeave(){
        
        getContentPane().setBackground(Color.WHITE);
        
        JLabel heading=new JLabel("Apply Leave (Student)");
        heading.setBounds(150,30,300,40);
        heading.setFont(new Font("Ubuntu",Font.BOLD,20));
        add(heading);
        
        JLabel lblrollno=new JLabel("Search by Roll Number:");
        lblrollno.setBounds(50,100,200,40);
        lblrollno.setFont(new Font("Ubuntu",Font.PLAIN,18));
        add(lblrollno);
        
        crollno=new Choice();
        crollno.setBounds(50,140,150,40);
        add(crollno);
        
        try{
            Conn c=new Conn();
            ResultSet rs=c.s.executeQuery("select * from student ");
            while(rs.next()){
                crollno.add(rs.getString("rollno"));
            }
            
        }catch(Exception e){
            e.printStackTrace();
        }
        
        JLabel lbldate=new JLabel("Date:");
        lbldate.setBounds(50,170,50,30);
        lbldate.setFont(new Font("Ubuntu",Font.PLAIN,18));
        add(lbldate);
        
        dcdate=new JDateChooser();
        dcdate.setBounds(50,200,150,25);
        add(dcdate);
        
        JLabel lbltime=new JLabel("Time Duration:");
        lbltime.setBounds(50,230,150,30);
        lbltime.setFont(new Font("Ubuntu",Font.PLAIN,18));
        add(lbltime);
        
        ctime=new Choice();
        ctime.setBounds(50,260,150,30);
        ctime.add("Full Day");
        ctime.add("Half Day");
        add(ctime);
        
        submit=new JButton("Submit");
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.setBounds(60,350,100,25);
        submit.setFont(new Font("Ubuntu",Font.PLAIN,18));
        submit.addActionListener(this);
        add(submit);
        
        cancel=new JButton("Cancel");
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.setBounds(200,350,100,25);
        cancel.setFont(new Font("Ubuntu",Font.PLAIN,18));
        cancel.addActionListener(this);
        add(cancel);
        
        setSize(500,550);
        setLocation(400,100);
        setLayout(null);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==submit){
            String rollno=crollno.getSelectedItem();
            String date=((JTextField)dcdate.getDateEditor().getUiComponent()).getText();
            String duration = ctime.getSelectedItem();
            
            String query="insert into studentleave values('"+rollno+"','"+date+"','"+duration+"')";
            
            try{
                Conn c =new Conn();
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Leave Confirmed");
                setVisible(false);               
            }catch(Exception e){
                e.printStackTrace();
            }
        }else{
            setVisible(false);
        }
    }
    
    public static void main(String[] args){
        new StudentLeave();
    }
    
}
