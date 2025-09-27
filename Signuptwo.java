package bank.management.system;


import javax.swing.*;
import java.awt.*;
import java.util.Random;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;


public class Signuptwo extends JFrame implements ActionListener{
    
    JTextField panTextField,aadharTextField,nameTextField;
    JButton next;
    JRadioButton syes,sno,eyes,eno;
    JComboBox religion,category, occupation,education,income;
    String formno;


    Signuptwo(String formno){
        this.formno=formno;

        setLayout(null);
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");



        JLabel additionalDetails=new JLabel("PAGE 2: Additional Details ");
        additionalDetails.setFont(new Font("Raleway", Font.BOLD,38));
        additionalDetails.setBounds(140,20,600,40);
        add(additionalDetails);

        JLabel name=new JLabel("Religion: ");
        name.setFont(new Font("Raleway", Font.BOLD,20));
        name.setBounds(100,140,100,30);
        add(name);

        String valReligion[]={"Hindu","Muslim","Sikh","Christian","Other"};
        religion=new JComboBox(valReligion);
        religion.setBounds(300,140,400,30);
        religion.setBackground(Color.white);
        add(religion);

        nameTextField=new JTextField();
        nameTextField.setFont(new Font("Raleway", Font.BOLD,14));
        nameTextField.setBounds(300,140,400,30);
        add(nameTextField);

        JLabel fname=new JLabel("Category: ");
        fname.setFont(new Font("Raleway", Font.BOLD,20));
        fname.setBounds(100,190,200,30);
        add(fname);

        String valcategory[]={"General","OBC","SC","ST","Others"};
        category=new JComboBox(valcategory);
        category.setBounds(300,190,400,30);
        category.setBackground(Color.white);
        add(category);
        JLabel dob=new JLabel("Income: ");
        dob.setFont(new Font("Raleway", Font.BOLD,20));
        dob.setBounds(100,240,200,30);
        add(dob);
        String incomecategory[]={"NULL","<150000",",<250000","<500000","Upto 1000000"};
        income=new JComboBox(incomecategory);
        income.setBounds(300,240,400,30);
        income.setBackground(Color.white);
        add(income);
        JLabel gender=new JLabel("Educational: ");
        gender.setFont(new Font("Raleway", Font.BOLD,20));
        gender.setBounds(100,290,200,30);
        add(gender);
        JLabel eId=new JLabel("Qualification: ");
        eId.setFont(new Font("Raleway", Font.BOLD,20));
        eId.setBounds(100,315,200,30);
        add(eId);

        String edecationval[]={"Non Graduation","Graduate","Post Graduation","Doctorate","Others"};
        education=new JComboBox(edecationval);
        education.setBounds(300,315,400,30);
        education.setBackground(Color.white);
        add(education);

        JLabel mstatus=new JLabel("Occupation: ");
        mstatus.setFont(new Font("Raleway", Font.BOLD,20));
        mstatus.setBounds(100,390,200,30);
        add(mstatus);

        String occupationval[]={"Salaried","Self Employed","Businessman","Student","Retired","Others"};
        occupation=new JComboBox(occupationval);
        occupation.setBounds(300,390,400,30);
        occupation.setBackground(Color.white);
        add(occupation);


        JLabel add=new JLabel("Pan Number: ");
        add.setFont(new Font("Raleway", Font.BOLD,20));
        add.setBounds(100,440,200,30);
        add(add);
        panTextField=new JTextField();
        panTextField.setFont(new Font("Raleway", Font.BOLD,14));
        panTextField.setBounds(300,440,400,30);
        add(panTextField);
        JLabel city=new JLabel("Aadhar Number: ");
        city.setFont(new Font("Raleway", Font.BOLD,20));
        city.setBounds(100,490,200,30);
        add(city);
        aadharTextField=new JTextField();
        aadharTextField.setFont(new Font("Raleway", Font.BOLD,14));
        aadharTextField.setBounds(300,490,400,30);
        add(aadharTextField);
        JLabel state=new JLabel("Senior Citizen: ");
        state.setFont(new Font("Raleway", Font.BOLD,20));
        state.setBounds(100,540,200,30);
        add(state);
        syes=new JRadioButton("Yes");
        syes.setBounds(300,540,100,30);
        syes.setBackground(Color.white);
        add(syes);

        sno=new JRadioButton("No");
        sno.setBounds(450,540,100,30);
        sno.setBackground(Color.white);
        add(sno);

        ButtonGroup maratialgroup=new ButtonGroup();
        maratialgroup.add(syes);
        maratialgroup.add(sno);

        JLabel pincode=new JLabel("Existing Account: ");
        pincode.setFont(new Font("Raleway", Font.BOLD,20));
        pincode.setBounds(100,590,200,30);
        add(pincode);

        eyes=new JRadioButton("Yes");
        eyes.setBounds(300,590,100,30);
        eyes.setBackground(Color.white);
        add(eyes);

        eno=new JRadioButton("No");
        eno.setBounds(450,590,100,30);
        eno.setBackground(Color.white);
        add(eno);

        ButtonGroup emaratialgroup=new ButtonGroup();
        emaratialgroup.add(eyes);
        emaratialgroup.add(eno);

        next=new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.white);
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBounds(620,660,80,30);
        next.addActionListener(this);
        add(next);


        getContentPane().setBackground(Color.white);
        setSize(850,800);
        setLocation(350,10);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        String sreligion=(String) religion.getSelectedItem();
        String scategory=(String) category.getSelectedItem();
        String sincome=(String) income.getSelectedItem();
        String seducation=(String) education.getSelectedItem();
        String soccupation=(String) occupation.getSelectedItem();
        String seniorcitizen=null;
        if(syes.isSelected()){
            seniorcitizen="Yes";
        } else if (sno.isSelected()) {
            seniorcitizen="No";
        }
        String existingaccount=null;
        if(eyes.isSelected()){
            existingaccount="Yes";
        } else if (eno.isSelected()) {
            existingaccount="No";
        }
        String span= panTextField.getText();
        String saadhar=aadharTextField.getText();


        try{

                bank.management.system.Conn c=new bank.management.system.Conn();
                String query="insert into signuptwo values('"+formno+"', '"+sreligion+"', '"+scategory+"','"+sincome+"', '"+seducation+"','"+soccupation+"','"+span+"','"+saadhar+"','"+seniorcitizen+"','"+existingaccount+"')";
                c.s.executeUpdate(query);

                setVisible(false);
                new bank.management.system.Signupthree(formno).setVisible(true);
        }
        catch (Exception e){
            System.out.println(e);
        }


    }



    public static void main(String[] args) {

        new Signuptwo(" ");
    }
}

