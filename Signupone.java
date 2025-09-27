package bank.management.system;


import javax.swing.*;
import java.awt.*;
import java.util.Random;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;


public class Signupone extends JFrame implements ActionListener{

    long random;
    JTextField nameTextField, fnameTextField,eidTextField,addrTextField,cityTextField,stateTextField, pinCodeTextField;
    JButton next;
    JRadioButton male, female,married,unmarried,others,child;
    JDateChooser dateChooser;


    Signupone(){

        setLayout(null);

        Random ran=new Random();
        long random=Math.abs(ran.nextLong() % 9000L)+ 1000L;

        JLabel fromno=new JLabel("Page 1: Personal Details");
        fromno.setFont(new Font("Raleway", Font.BOLD,22));
        fromno.setBounds(290,80,400,30);
        add(fromno);

        JLabel personalDetails=new JLabel("APPLICATION FORM No. " + random);
        personalDetails.setFont(new Font("Raleway", Font.BOLD,38));
        personalDetails.setBounds(140,20,600,40);
        add(personalDetails);

        JLabel name=new JLabel("Name: ");
        name.setFont(new Font("Raleway", Font.BOLD,20));
        name.setBounds(100,140,100,30);
        add(name);
        nameTextField=new JTextField();
        nameTextField.setFont(new Font("Raleway", Font.BOLD,14));
        nameTextField.setBounds(300,140,400,30);
        add(nameTextField);

        JLabel fname=new JLabel("Fathers Nmae: ");
        fname.setFont(new Font("Raleway", Font.BOLD,20));
        fname.setBounds(100,190,200,30);
        add(fname);
        fnameTextField=new JTextField();
        fnameTextField.setFont(new Font("Raleway", Font.BOLD,14));
        fnameTextField.setBounds(300,190,400,30);
        add(fnameTextField);
        JLabel dob=new JLabel("Date of Birth: ");
        dob.setFont(new Font("Raleway", Font.BOLD,20));
        dob.setBounds(100,240,200,30);
        add(dob);
        dateChooser=new JDateChooser();
        dateChooser.setBounds(300,240,200,30);
        dateChooser.setForeground(new Color(105,105,105));
        add(dateChooser);
        JLabel gender=new JLabel("Gender: ");
        gender.setFont(new Font("Raleway", Font.BOLD,20));
        gender.setBounds(100,290,200,30);
        add(gender);

        male=new JRadioButton("Male");
        male.setBounds(300,290,60,30);
        male.setBackground(Color.white);
        add(male);

        female=new JRadioButton("Female");
        female.setBounds(450,290,120,30);
        female.setBackground(Color.white);
        add(female);
        others=new JRadioButton("Single");
        others.setBounds(600,290,120,30);
        others.setBackground(Color.white);
        add(others);

        ButtonGroup gendergroup=new ButtonGroup();
        gendergroup.add(male);
        gendergroup.add(female);

        JLabel eId=new JLabel("Email Address: ");
        eId.setFont(new Font("Raleway", Font.BOLD,20));
        eId.setBounds(100,340,200,30);
        add(eId);
         eidTextField=new JTextField();
        eidTextField.setFont(new Font("Raleway", Font.BOLD,14));
        eidTextField.setBounds(300,340,400,30);
        add(eidTextField);
        JLabel mstatus=new JLabel("Marital Status: ");
        mstatus.setFont(new Font("Raleway", Font.BOLD,20));
        mstatus.setBounds(100,390,200,30);
        add(name);
        married=new JRadioButton("Married");
       married.setBounds(300,390,100,30);
        married.setBackground(Color.white);
        add(married);

        unmarried=new JRadioButton("Unmarried");
        unmarried.setBounds(450,390,100,30);
        unmarried.setBackground(Color.white);
        add(unmarried);
        child=new JRadioButton("Others");
        child.setBounds(630,390,100,30);
        child.setBackground(Color.white);
        add(child);
        ButtonGroup maratialgroup=new ButtonGroup();
        maratialgroup.add(married);
        maratialgroup.add(unmarried);
        maratialgroup.add(child);


        JLabel add=new JLabel("Address: ");
        add.setFont(new Font("Raleway", Font.BOLD,20));
        add.setBounds(100,440,200,30);
        add(add);
        addrTextField=new JTextField();
        addrTextField.setFont(new Font("Raleway", Font.BOLD,14));
        addrTextField.setBounds(300,440,400,30);
        add(addrTextField);
        JLabel city=new JLabel("City: ");
        city.setFont(new Font("Raleway", Font.BOLD,20));
        city.setBounds(100,490,200,30);
        add(city);
        cityTextField=new JTextField();
        cityTextField.setFont(new Font("Raleway", Font.BOLD,14));
        cityTextField.setBounds(300,490,400,30);
        add(cityTextField);
        JLabel state=new JLabel("State: ");
        state.setFont(new Font("Raleway", Font.BOLD,20));
        state.setBounds(100,540,200,30);
        add(state);
        stateTextField=new JTextField();
        stateTextField.setFont(new Font("Raleway", Font.BOLD,14));
        stateTextField.setBounds(300,540,400,30);
        add(stateTextField);
        JLabel pincode=new JLabel("Pin Code: ");
        pincode.setFont(new Font("Raleway", Font.BOLD,20));
        pincode.setBounds(100,590,200,30);
        add(pincode);
        pinCodeTextField=new JTextField();
        pinCodeTextField.setFont(new Font("Raleway", Font.BOLD,14));
        pinCodeTextField.setBounds(300,590,400,30);
        add(pinCodeTextField);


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
        String formno = ""+random;
        String name=nameTextField.getText();
        String fname=fnameTextField.getText();
        String dob=((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();
        String gender=null;
        if(male.isSelected()){
            gender="Male";
        } else if (female.isSelected()) {
            gender="Female";
        }
        String eid=eidTextField.getText();
        String mstatus=null;
        if(married.isSelected()){
            mstatus="Married";
        } else if (unmarried.isSelected()) {
            mstatus="Unmarried";
        } else if (child.isSelected()) {
            mstatus="Single";
        }
        String addr=addrTextField.getText();
        String city=cityTextField.getText();
        String state=stateTextField.getText();
        String pin=pinCodeTextField.getText();


        try{
            if(name.equals(" ")){
                JOptionPane.showMessageDialog(null,"Name is Required");
            }
            else {
                bank.management.system.Conn c=new bank.management.system.Conn();
                String query="insert into signup values('"+formno+"', '"+name+"', '"+fname+"','"+dob+"', '"+gender+"','"+eid+"','"+mstatus+"','"+addr+"','"+city+"','"+state+"','"+pin+"')";
                c.s.executeUpdate(query);
                setVisible(false);
                new bank.management.system.Signuptwo(formno).setVisible(true);
            }
        }
        catch (Exception e){
            System.out.println(e);
        }


    }



    public static void main(String[] args) {

        new Signupone();
    }
}
