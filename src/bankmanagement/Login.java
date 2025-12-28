
package bankmanagement;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class Login extends JFrame implements ActionListener{
    
    JButton login, signup,clear;
    JTextField cardtextfield;
    JPasswordField pintextfield;
    
    Login(){
        setLayout(null);
        setSize(800,480);
        setTitle("AUTOMATED TELLER MACHINE");
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
        Image i2=i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel label=new JLabel(i3);
        label.setBounds(70,10,100,100);
        add(label);
        
        JLabel label1=new JLabel("Welcome to ATM");
        label1.setFont(new Font("Osward",Font.BOLD,38));
        label1.setBounds(200,40,400,40);
        add(label1);
        
        JLabel label2=new JLabel("Card No:");
        label2.setFont(new Font("Raleway",Font.BOLD,28));
        label2.setBounds(120,150,150,30);
        add(label2);
        
        cardtextfield=new JTextField();
        cardtextfield.setBounds(300,150,230,30);
        cardtextfield.setFont(new Font("Arial",Font.BOLD,14));
        add(cardtextfield);
        
        JLabel label3=new JLabel("PIN:");
        label3.setFont(new Font("Raleway",Font.BOLD,28));
        label3.setBounds(120,220,250,30);
        add(label3);
        
        pintextfield=new JPasswordField();
        pintextfield.setBounds(300,220,230,30);
        pintextfield.setFont(new Font("Arial",Font.BOLD,14));
        add(pintextfield);
        
        login=new JButton("SIGN IN");
        login.setBounds(300,300,100,30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);
        
        clear=new JButton("CLEAR");
        clear.setBounds(430,300,100,30);
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.addActionListener(this);
        add(clear);
        
        signup=new JButton("SIGN UP");
        signup.setBounds(300,350,230,30);
        signup.setBackground(Color.BLACK);
        signup.setForeground(Color.WHITE);
        signup.addActionListener(this);
        add(signup);
        
        setLocation(350,200);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
       if (ae.getSource()==clear){
         cardtextfield.setText("");
         pintextfield.setText("");
       }else if(ae.getSource()==login){
           Conn conn=new Conn();
           String cardnumber=cardtextfield.getText();
           String pinnumber=pintextfield.getText();
           String query= "select * from login where cardnumber = '" +cardnumber+"' and pin='" +pinnumber+"'";
        
           try{
               ResultSet rs=conn.s.executeQuery(query);
               if(rs.next()){
                   setVisible(false);
                   new Transaction(pinnumber).setVisible(true);
               }else{
                   JOptionPane.showMessageDialog(null, "Incorrect cardnumber and pin");
               }
           }catch (Exception e){
               System.out.println(e);
           }
       
       }else if(ae.getSource()==signup){
           
           setVisible(false);
           new SignupOne().setVisible(true);
           
       }
    }
    
    public static void main(String args[]){
    new Login();
    }
    
}
