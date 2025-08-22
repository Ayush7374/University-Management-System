package university.management.system;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;

public class TeacherLeave extends JFrame implements ActionListener {
    Choice cempId,ctime;
    JDateChooser dcdate;
    JButton submit,cancel;
    
    TeacherLeave(){
        
        getContentPane().setBackground(Color.WHITE);
        
        JLabel heading=new JLabel("Apply Leave (Teacher)");
        heading.setBounds(150,30,300,40);
        heading.setFont(new Font("Ubuntu",Font.BOLD,20));
        add(heading);
        
        JLabel lblrollno=new JLabel("Search by Employee Id:");
        lblrollno.setBounds(50,100,200,40);
        lblrollno.setFont(new Font("Ubuntu",Font.PLAIN,18));
        add(lblrollno);
        
        cempId=new Choice();
        cempId.setBounds(50,140,150,40);
        add(cempId);
        
        try{
            Conn c=new Conn();
            ResultSet rs=c.s.executeQuery("select * from teacher ");
            while(rs.next()){
                cempId.add(rs.getString("empId"));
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
            String empId=cempId.getSelectedItem();
            String date=((JTextField)dcdate.getDateEditor().getUiComponent()).getText();
            String duration = ctime.getSelectedItem();
            
            String query="insert into teacherleave values('"+empId+"','"+date+"','"+duration+"')";
            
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
        new TeacherLeave();
    }
    
}
