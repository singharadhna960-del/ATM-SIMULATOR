
package bankmanagement;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.awt.event.*;

public class SignupTwo  extends JFrame implements ActionListener{
    
    long random;
    
    JTextField Pan, Adhaar;
    JButton next;
    JRadioButton syes, sno, eyes, eno;
    JComboBox religion, category, Income, Education, Occupation;
    String formno;
    
    SignupTwo(String formno){
        this.formno=formno;
        setLayout(null);
        
        Random ran=new Random();
        random=Math.abs((ran.nextLong() % 900L) +1000L);
        
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");
        
        JLabel form=new JLabel("APPLICATION FORM NO." + random);
        form.setFont(new Font("Raleway", Font.BOLD,38));
        form.setBounds(140,20,600,40);
        add(form);
        
        JLabel additionalDetails=new JLabel("Page 2: Additional Details");
        additionalDetails.setFont(new Font("Raleway", Font.BOLD,22));
        additionalDetails.setBounds(290,80,400,30);
        add(additionalDetails);
        
        JLabel Religion=new JLabel("Religion:");
        Religion.setFont(new Font("Raleway", Font.BOLD,20));
        Religion.setBounds(100,140,100,30);
        add(Religion);
        
        String valReligion[]= {"Hindu", "Muslim", "Sikh", "Christan","other"};
        religion= new JComboBox(valReligion);
        religion.setBounds(300,140,400,30);
        add(religion);
        
        JLabel Category=new JLabel("Category:");
        Category.setFont(new Font("Raleway", Font.BOLD,20));
        Category.setBounds(100,190,200,30);
        add(Category);
        
        String valCategory[]={"General","OBC", "SC","ST","Other"};
        category=new JComboBox(valCategory);
        category.setBounds(300,190,400,30);
        add(category);
        
        JLabel income=new JLabel("Income");
        income.setFont(new Font("Raleway", Font.BOLD,20));
        income.setBounds(100,240,200,30);
        add(income);
        
        String incomeCategory[]={"Null","< 1,50,000","<2,50,000","<5,00,000","upto 10,00,000"};
        Income=new JComboBox(incomeCategory);
        Income.setBounds(300,240,400,30);
        add(Income);
                
        
        JLabel eduation=new JLabel("Educational");
        eduation.setFont(new Font("Raleway", Font.BOLD,20));
        eduation.setBounds(100,290,200,30);
        add(eduation);
        
        
        JLabel qualification=new JLabel("Qualification:");
        qualification.setFont(new Font("Raleway", Font.BOLD,20));
        qualification.setBounds(100,315,200,30);
        add(qualification);
        
        String educationValue[]={"Non-Graduate","Graduate","Post - Graduation","Doctrate","Other"};
        Education=new JComboBox(educationValue);
        Education.setBounds(300,315,400,30);
        add(Education);
        
        JLabel occupation=new JLabel("Occupation:");
        occupation.setFont(new Font("Raleway", Font.BOLD,20));
        occupation.setBounds(100,390,200,30);
        add(occupation);
        
        String occupationValue[]={"Salaried","Self-Employed","Business","Student","Retired","Other"};
        Occupation=new JComboBox(occupationValue);
        Occupation.setBounds(300,390,400,30);
        add(Occupation);
        
       
        JLabel pan=new JLabel("PAN Number:");
        pan.setFont(new Font("Raleway", Font.BOLD,20));
        pan.setBounds(100,440,200,30);
        add(pan);
        
        Pan =new JTextField();
        Pan.setFont(new Font("Raleway", Font.BOLD, 14));
        Pan.setBounds(300,440,400,30);
        add(Pan);
        
        JLabel adhaar=new JLabel("Adhaar Number:");
        adhaar.setFont(new Font("Raleway", Font.BOLD,20));
        adhaar.setBounds(100,490,200,30);
        add(adhaar);
        
        Adhaar=new JTextField();
        Adhaar.setFont(new Font("Raleway", Font.BOLD, 14));
        Adhaar.setBounds(300,490,400,30);
        add(Adhaar);
        
        JLabel senior=new JLabel("Senior Citizen:");
        senior.setFont(new Font("Raleway", Font.BOLD,20));
        senior.setBounds(100,540,200,30);
        add(senior);
        
        syes = new JRadioButton("Yes"); 
        syes.setBounds(300,540,100,30);
        syes.setBackground(Color.WHITE);
        add(syes);
        
        sno = new JRadioButton("No");
        sno.setBounds(450,540,100,30);
        sno.setBackground(Color.WHITE);
        add(sno);
        
        ButtonGroup seniorgroup = new ButtonGroup();
        seniorgroup.add(syes);
        seniorgroup.add(sno);
        
        JLabel existing=new JLabel("Existing Account:");
        existing.setFont(new Font("Raleway", Font.BOLD,20));
        existing.setBounds(100,590,200,30);
        add(existing);

        eyes = new JRadioButton("Yes"); 
        eyes.setBounds(300,590,100,30);
        eyes.setBackground(Color.WHITE);
        add(eyes);
        
        eno = new JRadioButton("No");
        eno.setBounds(450,590,100,30);
        eno.setBackground(Color.WHITE);
        add(eno);
        
        ButtonGroup existinggroup = new ButtonGroup();
        existinggroup.add(eyes);
        existinggroup.add(eno);

        
        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBounds(620, 660,80,30);
        next.addActionListener(this);
        add(next);
        
        getContentPane().setBackground(new Color(204, 204, 255));
        
        setSize(850,800);
        setLocation(350,10);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        String formno = "" + random;
        String sreligion= (String) religion.getSelectedItem();
        String scategory= (String) category.getSelectedItem();
        String sincome= (String) Income.getSelectedItem();
        String seducation= (String) Education.getSelectedItem();
        String soccupation= (String) Occupation.getSelectedItem();
        String seniorcitizen=null;
        if(syes.isSelected()){
            seniorcitizen="Yes";
        }else if(sno.isSelected()){
            seniorcitizen="No";
        }
        
        
        String ExistingAccount=null;
        if(eyes.isSelected()){
            ExistingAccount="Yes";
        }else if(eno.isSelected()){
            ExistingAccount="No";
        }
        
        String span=Pan.getText();
        String sadhaar=Adhaar.getText();
        
        try{
                Conn c=new Conn();
                String query="insert into signuptwo values('"+formno+"', '"+sreligion+"', '"+scategory+"', '"+sincome+"', '"+seducation+"', '"+soccupation+"', '"+span+"', '"+sadhaar+"', '"+seniorcitizen+"', '"+ExistingAccount+"')";
                c.s.executeUpdate(query);
                
                setVisible(false);
                new SignupThree(formno).setVisible(true);
            }
        
        catch(Exception e){
            System.out.println(e);
        }
   
    }
    
    public static void main(String args[]){
        new SignupTwo("");
    }
}

