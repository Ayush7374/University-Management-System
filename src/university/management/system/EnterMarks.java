
package university.management.system;
import java.awt.Color;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class EnterMarks extends JFrame implements ActionListener {
    
    Choice crollno;
    JComboBox cbsemester;
    JTextField tfsub1,tfsub2,tfsub3,tfsub4,tfsub5,tfmarks1,tfmarks2,tfmarks3,tfmarks4,tfmarks5;
    JButton cancel,submit;
    
    EnterMarks(){
        setSize(1000,600);
        setLocation(200,40);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/exam2.o.jpg"));
        Image i2=i1.getImage().getScaledInstance(500,300, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(550,50,400,300);
        add(image);
        
        JLabel heading=new JLabel("Enter Marks of Student");
        heading.setBounds(50,20,400,50);
        heading.setFont(new Font("Tahoma",Font.BOLD,28));
        add(heading);
        
        JLabel lblrollnumber = new JLabel("Select Roll Number :");
        lblrollnumber.setBounds(50,100,200,20);
        lblrollnumber.setFont(new Font("ubuntu",Font.PLAIN,18));
        add(lblrollnumber);
        
        crollno=new Choice();
        crollno.setBounds(250,100,200,20);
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
        
        JLabel lblsemester= new JLabel("Select Semester:");
        lblsemester.setBounds(50,150,150,20);
        lblsemester.setFont(new Font("ubuntu",Font.PLAIN,18));
        add(lblsemester);
        
        String semester[]={"1st sem","2nd sem","3rd sem","4th sem","5th sem","6th sem","7th sem","8th sem"};
        cbsemester = new JComboBox(semester);
        cbsemester.setBackground(Color.WHITE);
        cbsemester.setBounds(250,150,200,20);
        add(cbsemester);
        
        JLabel lblentersubject= new JLabel("Enter Subject:");
        lblentersubject.setBounds(100,230,150,20);
        lblentersubject.setFont(new Font("ubuntu",Font.PLAIN,18));
        add(lblentersubject);
        
        JLabel lblentermarks= new JLabel("Enter Marks:");
        lblentermarks.setBounds(330,230,150,20);
        lblentermarks.setFont(new Font("ubuntu",Font.PLAIN,18));
        add(lblentermarks);
        
        tfsub1=new JTextField();
        tfsub1.setBounds(60,270,200,20);
        add(tfsub1);
        
        tfsub2=new JTextField();
        tfsub2.setBounds(60,300,200,20);
        add(tfsub2);
        
        tfsub3=new JTextField();
        tfsub3.setBounds(60,330,200,20);
        add(tfsub3);
        
        tfsub4=new JTextField();
        tfsub4.setBounds(60,360,200,20);
        add(tfsub4);
        
        tfsub5=new JTextField();
        tfsub5.setBounds(60,390,200,20);
        add(tfsub5);
        
        tfmarks1=new JTextField();
        tfmarks1.setBounds(280,270,200,20);
        add(tfmarks1);
        
        tfmarks2=new JTextField();
        tfmarks2.setBounds(280,300,200,20);
        add(tfmarks2);
        
        tfmarks3=new JTextField();
        tfmarks3.setBounds(280,330,200,20);
        add(tfmarks3);
        
        tfmarks4=new JTextField();
        tfmarks4.setBounds(280,360,200,20);
        add(tfmarks4);
        
        tfmarks5=new JTextField();
        tfmarks5.setBounds(280,390,200,20);
        add(tfmarks5);
        
        submit= new JButton("Submit");
        submit.setBounds(100,450,150,30);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setFont(new Font("Tahoma",Font.BOLD,15)); 
        add(submit);
        
        cancel= new JButton("Back");
        cancel.setBounds(300,450,150,30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoma",Font.BOLD,15)); 
        add(cancel);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==submit){
            try{
                Conn c = new Conn();
                
                String query1="insert into subject values('"+crollno.getSelectedItem()+"','"+cbsemester.getSelectedItem()+"','"+tfsub1.getText()+"','"+tfsub2.getText()+"','"+tfsub3.getText()+"','"+tfsub4.getText()+"','"+tfsub5.getText()+"')";
                String query2="insert into marks values('"+crollno.getSelectedItem()+"','"+cbsemester.getSelectedItem()+"','"+tfmarks1.getText()+"','"+tfmarks2.getText()+"','"+tfmarks3.getText()+"','"+tfmarks4.getText()+"','"+tfmarks5.getText()+"')";
                c.s.executeUpdate(query1);
                c.s.executeUpdate(query2);
                
                JOptionPane.showMessageDialog(null,"Marks Inserted Successfully !");
                
                setVisible(false);
            }catch(Exception e){
                e.printStackTrace();
            }
        }else{
            setVisible(false);
        }
    }
    
    public static void main(String[] args){
        new EnterMarks();
    }
    
}
