package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class FeeStructure extends JFrame {
    JTable table;
    FeeStructure(){
        setSize(1000,600);
        setLocation(200,100);
        setLayout(null);
        
        getContentPane().setBackground(Color.WHITE);
        
        JLabel heading=new JLabel("Fee Structure");
        heading.setBounds(50,10,300,30);
        heading.setFont(new Font("Tahoma",Font.BOLD,30));
        add(heading);
        
        table=new JTable();
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from fee");
            table.setModel(DbUtils.resultSetToTableModel(rs));
            
        }catch(Exception e){
            e.printStackTrace();
        }
        
        JScrollPane jsp=new JScrollPane(table);
        jsp.setBounds(0,60,1000,500);
        add(jsp);
        
        setVisible(true);
    }
    public static void main(String[] args){
        new FeeStructure();
        
    }
    
}
