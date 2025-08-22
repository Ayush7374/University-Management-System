package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateTeacher extends JFrame implements ActionListener  {
    JLabel labelempid;
    JTextField tfaddress,tfphone,tfemail,tfcourse,tfbranch;
    JButton submit,cancel;
    Choice cEmpId;
    
    UpdateTeacher(){
        setSize(900,650);
        setLocation(250,30);
        
        setLayout(null);
        
        JLabel heading=new JLabel("Update Teacher Details");
        heading.setBounds(50,20,300,50);
        heading.setFont(new Font("ubuntu",Font.ITALIC,28));
        add(heading);
        
        JLabel lblrollnumber = new JLabel("Select Employee Id:");
        lblrollnumber.setBounds(50,100,200,20);
        lblrollnumber.setFont(new Font("ubuntu",Font.PLAIN,18));
        add(lblrollnumber);
        
        cEmpId=new Choice();
        cEmpId.setBounds(250,100,200,20);
        add(cEmpId);
        
        try{
            Conn c=new Conn();
            ResultSet rs=c.s.executeQuery("select * from teacher ");
            while(rs.next()){
                cEmpId.add(rs.getString("empId"));
            }
            
        }catch(Exception e){
            e.printStackTrace();
        }
        
        JLabel lblname=new JLabel("Name:");
        lblname.setBounds(50,150,100,30);
        lblname.setFont(new Font("serif",Font.BOLD,18));
        add(lblname);
        
        JLabel labelname = new JLabel();
        labelname.setBounds(180,150,180,30);
        labelname.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(labelname);
        
        JLabel lblfname= new JLabel("Father's Name:");
        lblfname.setBounds(450,150,200,30);
        lblfname.setFont(new Font("serif",Font.BOLD,18));
        add(lblfname);
        
        JLabel labelfname=new JLabel();
        labelfname.setBounds(650,150,180,30);
        labelfname.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(labelfname);
        
        JLabel lblrollno=new JLabel("Employee Id:");
        lblrollno.setBounds(50,200,150,30);
        lblrollno.setFont(new Font("serif",Font.BOLD,18));
        add(lblrollno);
        
        labelempid = new JLabel();
        labelempid.setBounds(200,200,150,30);
        labelempid.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(labelempid);
        
        JLabel lbldob=new JLabel("Date Of Birth:");
        lbldob.setBounds(450,200,200,30);
        lbldob.setFont(new Font("serif",Font.BOLD,18));
        add(lbldob);
        
        JLabel labeldob=new JLabel();
        labeldob.setBounds(650,200,180,30);
        labeldob.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(labeldob);
        
        JLabel lbladdress = new JLabel("Address:");
        lbladdress.setBounds(50,250,100,30);
        lbladdress.setFont(new Font("serif",Font.BOLD,18));
        add(lbladdress);
        
        tfaddress = new JTextField();
        tfaddress.setBounds(180,250,180,30);
        add(tfaddress);
        
        JLabel lblphone=new JLabel("Phone:");
        lblphone.setBounds(450,250,100,30);
        lblphone.setFont(new Font("serif",Font.BOLD,18));
        add(lblphone);
        
        tfphone = new JTextField();
        tfphone.setBounds(650,250,180,30);
        add(tfphone);
        
        
        JLabel lblemail = new JLabel("Email:");
        lblemail.setBounds(50,300,100,30);
        lblemail.setFont(new Font("serif",Font.BOLD,18));
        add(lblemail);
        
        tfemail = new JTextField();
        tfemail.setBounds(180,300,180,30);
        add(tfemail);
        
        JLabel lblx=new JLabel("Class X (%):");
        lblx.setBounds(450,300,150,30);
        lblx.setFont(new Font("serif",Font.BOLD,18));
        add(lblx);
        
        JLabel labelx = new JLabel();
        labelx.setBounds(650,300,180,30);
        labelx.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(labelx);
        
        JLabel lblxii=new JLabel("Class XII (%):");
        lblxii.setBounds(50,350,150,30);
        lblxii.setFont(new Font("serif",Font.BOLD,18));
        add(lblxii);
        
        JLabel labelxii = new JLabel();
        labelxii.setBounds(180,350,180,30);
        labelxii.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(labelxii);
        
        JLabel lblaadhar=new JLabel("Aadhar Number:");
        lblaadhar.setBounds(450,350,200,30);
        lblaadhar.setFont(new Font("serif",Font.BOLD,18));
        add(lblaadhar);
        
        JLabel labelaadhar = new JLabel();
        labelaadhar.setBounds(650,350,180,30);
        labelaadhar.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(labelaadhar);
        
        JLabel lblcourse=new JLabel("Qualification:");
        lblcourse.setBounds(50,400,150,30);
        lblcourse.setFont(new Font("serif",Font.BOLD,18));
        add(lblcourse);
        
        tfcourse=new JTextField();
        tfcourse.setBounds(180,400,180,30);
        add(tfcourse);
        
        JLabel lblbranch=new JLabel("Department:");
        lblbranch.setBounds(450,400,100,30);
        lblbranch.setFont(new Font("serif",Font.BOLD,18));
        add(lblbranch);
        
        tfbranch=new JTextField();
        tfbranch.setBounds(650,400,180,30);
        add(tfbranch);
        
        try{
           Conn c = new Conn();
           String query="select* from teacher where empId='"+cEmpId.getSelectedItem()+"'";
           ResultSet rs= c.s.executeQuery(query);
           while(rs.next()){
               labelname.setText(rs.getString("name"));
               labelfname.setText(rs.getString("fname"));
               labeldob.setText(rs.getString("dob"));
               tfaddress.setText(rs.getString("address"));
               tfphone.setText(rs.getString("phone"));
               tfemail.setText(rs.getString("email"));
               labelx.setText(rs.getString("class_x"));
               labelxii.setText(rs.getString("class_xii"));
               labelaadhar.setText(rs.getString("aadhar"));
               labelempid.setText(rs.getString("empId"));
               tfcourse.setText(rs.getString("education"));
               tfbranch.setText(rs.getString("department"));
           }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        cEmpId.addItemListener(new ItemListener(){
            public void itemStateChanged(ItemEvent ie){
                try{
                    Conn c = new Conn();
                    String query="select* from teacher where empId='"+cEmpId.getSelectedItem()+"'";
                    ResultSet rs= c.s.executeQuery(query);
                    while(rs.next()){
                        labelname.setText(rs.getString("name"));
                        labelfname.setText(rs.getString("fname"));
                        labeldob.setText(rs.getString("dob"));
                        tfaddress.setText(rs.getString("address"));
                        tfphone.setText(rs.getString("phone"));
                        tfemail.setText(rs.getString("email"));
                        labelx.setText(rs.getString("class_x"));
                        labelxii.setText(rs.getString("class_xii"));
                        labelaadhar.setText(rs.getString("aadhar"));
                        labelempid.setText(rs.getString("empId"));
                        tfcourse.setText(rs.getString("education"));
                        tfbranch.setText(rs.getString("department"));
                }
            }catch(Exception e){
            e.printStackTrace();
         }
                
            }
       });
        
        submit= new JButton("Update");
        submit.setBounds(250,500,100,40);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setFont(new Font("Tahoma",Font.BOLD,15)); 
        add(submit);
        
        cancel= new JButton("Cancel");
        cancel.setBounds(450,500,100,40);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoma",Font.BOLD,15)); 
        add(cancel);
             
       
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()== submit){
            String empId=labelempid.getText();
            String address=tfaddress.getText();
            String phone=tfphone.getText();
            String email=tfemail.getText();
            String course=tfcourse.getText();
            String branch=tfbranch.getText();
            
            try{
                String query="update teacher set address='"+address+"',phone='"+phone+"',email='"+email+"',education='"+course+"',department='"+branch+"' where empId='"+empId+"'";
                Conn conn =new Conn();
                conn.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(null,"Teacher Details Updated Successfully!");
                setVisible(false);
            }catch(Exception e){
                e.printStackTrace();
            }
        }else{
            setVisible(false);
        }
    }
    public static void main(String[] args){
        new UpdateTeacher();
    }
    
}
