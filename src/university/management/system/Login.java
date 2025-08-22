package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {
    JButton login,cancel;
    JTextField jfusername;
    JPasswordField jfpassword;
    Login(){
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel lblusername=new JLabel("Username:");
        lblusername.setBounds(40,40,100,30);
        add(lblusername);
        
        jfusername=new JTextField();
        jfusername.setBounds(150,40,150,30);
        add(jfusername);
        
        JLabel lblpassword=new JLabel("Password:");
        lblpassword.setBounds(40,100,100,30);
        add(lblpassword);
        
        jfpassword=new JPasswordField();
        jfpassword.setBounds(150,100,150,30);
        add(jfpassword);
        
        login= new JButton("Login");
        login.setBounds(50,160,100,40);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        login.setFont(new Font("Ubuntu",Font.BOLD,15)); 
        add(login);
        
        cancel=new JButton("Cancel");
        cancel.setBounds(190,160,100,40);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Ubuntu",Font.BOLD,15));
        
        add(cancel);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/second1.PNG"));
//        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/second.JPG"));

        Image i2=i1.getImage().getScaledInstance(300,300,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(300,-30,400,400);
        add(image);
        
        setSize(700,400);
        setLocation(400,250);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==login){
            String username=jfusername.getText();
            String password=jfpassword.getText();
            
            String query="select * from login where username='"+username+"' and password='"+password+"'";
            
            try{
                Conn c = new Conn();
                ResultSet rs=c.s.executeQuery(query);
                
                if(rs.next()){
                    setVisible(false);
                    new Project();
                }else{
                    JOptionPane.showMessageDialog(null,"Invalid username or password");
                    setVisible(false);
                }
            }catch(Exception e){
                e.printStackTrace();
            }
        }else if(ae.getSource()==cancel){
            setVisible(false);
        }
    }

    public static void main(String[] args){
        new Login();
    }
}
