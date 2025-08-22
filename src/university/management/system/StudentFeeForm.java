package university.management.system;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class StudentFeeForm extends JFrame implements ActionListener {
    
    Choice crollno;
    JComboBox cbcourse,cbbranch,cbsemester;
    JLabel labeltotal;
    JButton back,update,pay;
    
    StudentFeeForm(){
        setSize(900,500);
        setLocation(300,100);
        setLayout(null);
        
        getContentPane().setBackground(Color.WHITE);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/fee5.jpg"));
        Image i2=i1.getImage().getScaledInstance(450,250,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(410,20,500,300);
        add(image);
        
        JLabel lblrollnumber = new JLabel("Select Roll Number : ");
        lblrollnumber.setBounds(40,60,180,20);
        lblrollnumber.setFont(new Font("ubuntu",Font.PLAIN,18));
        add(lblrollnumber);
        
        crollno=new Choice();
        crollno.setBounds(220,60,150,20);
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
        
        JLabel lblname=new JLabel("Name :");
        lblname.setBounds(40,100,100,20);
        lblname.setFont(new Font("Tahoma",Font.BOLD,16));
        add(lblname);
        
        JLabel labelname = new JLabel();
        labelname.setBounds(220,100,100,20);
        labelname.setFont(new Font("Tahoma",Font.PLAIN,16));
        add(labelname);
        
        JLabel lblfname= new JLabel("Father's Name :");
        lblfname.setBounds(40,140,200,20);
        lblfname.setFont(new Font("Tahoma",Font.BOLD,16));
        add(lblfname);
        
        JLabel labelfname=new JLabel();
        labelfname.setBounds(220,140,180,20);
        labelfname.setFont(new Font("Tahoma",Font.PLAIN,16));
        add(labelfname);
        
        try{
           Conn c = new Conn();
           String query="select* from student where rollno='"+crollno.getSelectedItem()+"'";
           ResultSet rs= c.s.executeQuery(query);
           while(rs.next()){
               labelname.setText(rs.getString("name"));
               labelfname.setText(rs.getString("fname"));
           }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        crollno.addItemListener(new ItemListener(){
            public void itemStateChanged(ItemEvent ie){
                try{
                    Conn c = new Conn();
                    String query="select* from student where rollno='"+crollno.getSelectedItem()+"'";
                    ResultSet rs= c.s.executeQuery(query);
                    while(rs.next()){
                        labelname.setText(rs.getString("name"));
                        labelfname.setText(rs.getString("fname"));
                }
            }catch(Exception e){
            e.printStackTrace();
         }  
            }
       });
        
        JLabel lblcourse=new JLabel("Course :");
        lblcourse.setBounds(40,180,100,20);
        lblcourse.setFont(new Font("Tahoma",Font.BOLD,16));
        add(lblcourse);
        
        String course[]={"BTech","MTech","BCA","Bsc","MCA","Msc","Bcom","Mcom"};
        cbcourse=new JComboBox(course);
        cbcourse.setBounds(220,180,150,20);
        cbcourse.setBackground(Color.WHITE);
        add(cbcourse);
        
        JLabel lblbranch=new JLabel("Branch :");
        lblbranch.setBounds(40,220,100,20);
        lblbranch.setFont(new Font("Tahoma",Font.BOLD,16));
        add(lblbranch);
        
        String branch[]={"Computer Science","Electronics","IT","Mechanical","Civil"};
        cbbranch=new JComboBox(branch);
        cbbranch.setBounds(220,220,150,20);
        cbbranch.setBackground(Color.WHITE);
        add(cbbranch);
        
        JLabel lblsemester = new JLabel("Semester :");
        lblsemester.setBounds(40,260,100,20);
        lblsemester.setFont(new Font("Tahoma",Font.BOLD,16));
        add(lblsemester);
        
        String semester[]={"semester1","semester2","semester3","semester4","semester5","semester6","semester7","semester8"};
        cbsemester = new JComboBox(semester);
        cbsemester.setBackground(Color.WHITE);
        cbsemester.setBounds(220,260,150,20);
        add(cbsemester);
        
        JLabel lbltotal=new JLabel("Payable Amount:");
        lbltotal.setBounds(40,300,150,20);
        lbltotal.setFont(new Font("Tahoma",Font.BOLD,16));
        add(lbltotal);
        
        labeltotal=new JLabel();
        labeltotal.setBounds(220,300,150,20);
        labeltotal.setFont(new Font("Tahoma",Font.BOLD,16));
        add(labeltotal);
        
        update= new JButton("Update");
        update.setBounds(60,400,100,30);
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        update.addActionListener(this);
        update.setFont(new Font("Tahoma",Font.BOLD,15)); 
        add(update);
        
        pay= new JButton("Pay Fee");
        pay.setBounds(220,400,150,30);
        pay.setBackground(Color.BLACK);
        pay.setForeground(Color.WHITE);
        pay.addActionListener(this);
        pay.setFont(new Font("Tahoma",Font.BOLD,15)); 
        add(pay);
        
        back= new JButton("Back");
        back.setBounds(420,400,100,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        back.setFont(new Font("Tahoma",Font.BOLD,15)); 
        add(back);
        
        
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        
        if(ae.getSource()==update){
            String course=(String) cbcourse.getSelectedItem();
            String semester= (String) cbsemester.getSelectedItem();
            try{
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery("select * from fee where course='"+course+"'");
                while(rs.next()){
                labeltotal.setText(rs.getString(semester));
            }
            }catch(Exception e){
                e.printStackTrace();
            }
            
        }else if(ae.getSource()==pay){
            String rollno=crollno.getSelectedItem();
            String course=(String) cbcourse.getSelectedItem();
            String semester= (String) cbsemester.getSelectedItem();
            String branch=(String) cbbranch.getSelectedItem();
            String total= labeltotal.getText();
            try{
                Conn c = new Conn();
                String query="insert into collegefee values('"+rollno+"','"+course+"','"+branch+"','"+semester+"','"+total+"')";
                c.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(null,"College fee submitted successfully");
                setVisible(false);
            }catch(Exception e){
                e.printStackTrace();
            }
        }else{
            setVisible(false);
        }
    }
    public static void main(String[] args){
        new StudentFeeForm();
    }
    
}
