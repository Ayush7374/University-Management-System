package university.management.system;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;

public class ExaminationDetails extends JFrame implements ActionListener {
    
    JTextField search;
    JButton submit,cancel;
    JTable table;
   
    ExaminationDetails(){
        setSize(1000,450);
        setLocation(200,100);
        setLayout(null);
        
        getContentPane().setBackground(Color.WHITE);
        
        JLabel heading=new JLabel("Check Result");
        heading.setBounds(70,15,200,30);
        heading.setFont(new Font("Tahoma",Font.BOLD,24));
        add(heading);
        
        search = new JTextField();
        search.setBounds(70,100,200,30);
        add(search);
        
        submit= new JButton("Result");
        submit.setBounds(320,100,150,30);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setFont(new Font("Tahoma",Font.BOLD,15)); 
        add(submit);
        
        cancel= new JButton("Back");
        cancel.setBounds(500,100,150,30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoma",Font.BOLD,15)); 
        add(cancel);
        
        table= new JTable();
        table.setFont(new Font("Tahoma",Font.PLAIN,20));
        
        JScrollPane jsp=new JScrollPane(table);
        jsp.setBounds(0,150,1000,300);
        add(jsp);
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select* from student");
            table.setModel(DbUtils.resultSetToTableModel(rs));
           
        }catch(Exception e){
            e.printStackTrace();
        }
        
        table.addMouseListener(new MouseAdapter(){
            public void mouseClicked(MouseEvent me){
                int row=table.getSelectedRow();
                search.setText(table.getModel().getValueAt(row, 2).toString());
            }
        });
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==submit){
            setVisible(false);
            new Marks(search.getText());
        }else{
            setVisible(false);
        }
    }
    
    public static void main(String[] args){
        new ExaminationDetails();
    }
    
}
