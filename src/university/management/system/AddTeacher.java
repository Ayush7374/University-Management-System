
package university.management.system;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.awt.event.*;
import com.toedter.calendar.JDateChooser;

public class AddTeacher extends JFrame implements ActionListener  {
    JLabel labelempid;
    JTextField tfname,tffname,tfaddress,tfphone,tfemail,tfx,tfxii,tfaadhar;
    JDateChooser dcdob;
    JComboBox cbeducation,cbdepartment;
    JButton submit,cancel;
    
    Random random=new Random();
    long first3=Math.abs((random.nextLong() % 900L)+100L);
    
    AddTeacher(){
        setSize(900,700);
        setLocation(250,30);
        
        setLayout(null);
        
        JLabel heading=new JLabel("New Teacher Details");
        heading.setBounds(330,50,300,50);
        heading.setFont(new Font("ubuntu",Font.BOLD,28));
        add(heading);
        
        JLabel lblname=new JLabel("Name:");
        lblname.setBounds(50,150,100,30);
        lblname.setFont(new Font("ubuntu",Font.BOLD,18));
        add(lblname);
        
        tfname = new JTextField();
        tfname.setBounds(180,150,180,30);
        add(tfname);
        
        JLabel lblfname= new JLabel("Father's Name:");
        lblfname.setBounds(450,150,200,30);
        lblfname.setFont(new Font("ubuntu",Font.BOLD,18));
        add(lblfname);
        
        tffname=new JTextField();
        tffname.setBounds(650,150,180,30);
        add(tffname);
        
        JLabel lblempid=new JLabel("Employee Id:");
        lblempid.setBounds(50,200,150,30);
        lblempid.setFont(new Font("ubuntu",Font.BOLD,18));
        add(lblempid);
        
        labelempid = new JLabel("101"+first3);
        labelempid.setBounds(200,200,150,30);
        labelempid.setFont(new Font("ubuntu",Font.BOLD,18));
        add(labelempid);
        
        JLabel lbldob=new JLabel("Date Of Birth:");
        lbldob.setBounds(450,200,200,30);
        lbldob.setFont(new Font("ubuntu",Font.BOLD,18));
        add(lbldob);
        
        dcdob=new JDateChooser();
        dcdob.setBounds(650,200,180,30);
        add(dcdob);
        
        JLabel lbladdress = new JLabel("Address:");
        lbladdress.setBounds(50,250,100,30);
        lbladdress.setFont(new Font("ubuntu",Font.BOLD,18));
        add(lbladdress);
        
        tfaddress = new JTextField();
        tfaddress.setBounds(180,250,180,30);
        add(tfaddress);
        
        JLabel lblphone=new JLabel("Phone:");
        lblphone.setBounds(450,250,100,30);
        lblphone.setFont(new Font("ubuntu",Font.BOLD,18));
        add(lblphone);
        
        tfphone = new JTextField();
        tfphone.setBounds(650,250,180,30);
        add(tfphone);
        
        
        JLabel lblemail = new JLabel("Email:");
        lblemail.setBounds(50,300,100,30);
        lblemail.setFont(new Font("ubuntu",Font.BOLD,18));
        add(lblemail);
        
        tfemail = new JTextField();
        tfemail.setBounds(180,300,180,30);
        add(tfemail);
        
        JLabel lblx=new JLabel("Class X (%):");
        lblx.setBounds(450,300,150,30);
        lblx.setFont(new Font("ubuntu",Font.BOLD,18));
        add(lblx);
        
        tfx = new JTextField();
        tfx.setBounds(650,300,180,30);
        add(tfx);
        
        JLabel lblxii=new JLabel("Class XII (%):");
        lblxii.setBounds(50,350,150,30);
        lblxii.setFont(new Font("ubuntu",Font.BOLD,18));
        add(lblxii);
        
        tfxii = new JTextField();
        tfxii.setBounds(180,350,180,30);
        add(tfxii);
        
        JLabel lblaadhar=new JLabel("Aadhar Number:");
        lblaadhar.setBounds(450,350,200,30);
        lblaadhar.setFont(new Font("ubuntu",Font.BOLD,18));
        add(lblaadhar);
        
        tfaadhar = new JTextField();
        tfaadhar.setBounds(650,350,180,30);
        add(tfaadhar);
        
        JLabel lblcourse=new JLabel("Qualification:");
        lblcourse.setBounds(50,400,120,30);
        lblcourse.setFont(new Font("ubuntu",Font.BOLD,18));
        add(lblcourse);
        
        String education[]={"B.Tech","BCA","BBA","MCA","MBA","Bsc","Msc","BA","B.Com","M.com","M.Tech"};
        cbeducation=new JComboBox(education);
        cbeducation.setBounds(180,400,180,30);
        cbeducation.setBackground(Color.WHITE);
        add(cbeducation);
        
        JLabel lbldept=new JLabel("Department:");
        lbldept.setBounds(450,400,120,30);
        lbldept.setFont(new Font("ubuntu",Font.BOLD,18));
        add(lbldept);
        
        String department[]={"Computer Science","Electronics","IT","Mechanical","Civil"};
        cbdepartment=new JComboBox(department);
        cbdepartment.setBounds(650,400,180,30);
        cbdepartment.setBackground(Color.WHITE);
        add(cbdepartment);
        
        submit= new JButton("Submit");
        submit.setBounds(250,550,100,40);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setFont(new Font("Ubuntu",Font.BOLD,15)); 
        add(submit);
        
        cancel= new JButton("Cancel");
        cancel.setBounds(450,550,100,40);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Ubuntu",Font.BOLD,15)); 
        add(cancel);
             
       
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()== submit){
            String name=tfname.getText();
            String fname=tffname.getText();
            String rollno=labelempid.getText();
            String dob= ((JTextField) dcdob.getDateEditor().getUiComponent()).getText();
            String address=tfaddress.getText();
            String phone=tfphone.getText();
            String email=tfemail.getText();
            String x=tfx.getText();
            String xii=tfxii.getText();
            String aadhar=tfaadhar.getText();
            String education=(String)cbeducation.getSelectedItem();
            String department=(String)cbdepartment.getSelectedItem();
            
            try{
                String query="insert into teacher values('"+name+"','"+fname+"',"+ "'"+rollno+"','"+dob+"','"+address+"','"+phone+"','"+email+"','"+x+"','"+xii+"','"+aadhar+"','"+education+"','"+department+"')";
                Conn conn =new Conn();
                conn.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(null,"Teacher Details Inserted Successfully!");
                setVisible(false);
            }catch(Exception e){
                e.printStackTrace();
            }
        }else{
            setVisible(false);
        }
    }
    public static void main(String[] args){
        new AddTeacher();
    }
    
}
