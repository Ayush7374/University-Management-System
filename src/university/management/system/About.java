package university.management.system;

import javax.swing.*;
import java.awt.*;

public class About extends JFrame {
    About(){
        setSize(750,600);
        setLocation(400,100);
        setLayout(null);
        
        getContentPane().setBackground(Color.WHITE);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/ppp2.jpg"));
        Image i2=i1.getImage().getScaledInstance(320,210,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(400,0,300,200);
        add(image);
        
        
        JLabel heading=new JLabel("<html>University<br>Management System</html>");
        heading.setBounds(60,20,500,100);
        heading.setFont(new Font("Tahoma",Font.BOLD,30));
        add(heading);
        
        JLabel lblname = new JLabel("DEVELOPED BY : CodeWithAyush");
        lblname.setBounds(60,220,500,40);
        lblname.setFont(new Font("Tahoma",Font.BOLD,26));
        add(lblname);
        
        JLabel lblrollno=new JLabel("Roll Number : 100240713");
        lblrollno.setBounds(60,280,300,30);
        lblrollno.setFont(new Font("Tahoma",Font.PLAIN,24));
        add(lblrollno);
        
        JLabel lblcontact= new JLabel("Contact : codewithayush07@gmail.com");
        lblcontact.setBounds(60,330,400,30);
        lblcontact.setFont(new Font("Tahoma",Font.PLAIN,20));
        add(lblcontact);
        
        setVisible(true);
    }
    public static void main(String[] args){
        new About();
    }
    
}
