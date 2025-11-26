package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddDrivers extends JFrame implements ActionListener{
    JButton add, cancel;
    JTextField tfname, tfcompany, tfage, tfmodel, tflocation;
    JComboBox gendercombo, availablecombo;

    AddDrivers(){
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading=new JLabel("Add Drivers");
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        heading.setBounds(150, 10, 200, 30);
        add(heading);

        // NAME
        JLabel lblname=new JLabel("Name");
        lblname.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblname.setBounds(60, 70, 120, 30);
        add(lblname);

        tfname=new JTextField();
        tfname.setBounds(200, 70, 150, 30);
        add(tfname);

        // AGE
        JLabel lblage=new JLabel("Age");
        lblage.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblage.setBounds(60, 120, 120, 30);
        add(lblage);

        tfage=new JTextField();
        tfage.setBounds(200, 120, 150, 30);
        add(tfage);

        // GENDER
        JLabel lblgender=new JLabel("Gender");
        lblgender.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblgender.setBounds(60, 170, 120, 30);
        add(lblgender);

        String genderOptions[]={"Male","Female"};
        gendercombo=new JComboBox(genderOptions);
        gendercombo.setBounds(200, 170, 150, 30);
        gendercombo.setBackground(Color.WHITE);
        add(gendercombo);

        // COMPANY
        JLabel lblcompany=new JLabel("Car Company");
        lblcompany.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblcompany.setBounds(60, 220, 120, 30);
        add(lblcompany);

        tfcompany=new JTextField();
        tfcompany.setBounds(200, 220, 150, 30);
        add(tfcompany);

        // MODEL
        JLabel lblmodel=new JLabel("Car Model");
        lblmodel.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblmodel.setBounds(60, 270, 120, 30);
        add(lblmodel);

        tfmodel=new JTextField();
        tfmodel.setBounds(200, 270, 150, 30);
        add(tfmodel);

        // AVAILABLE
        JLabel lblavailable=new JLabel("Available");
        lblavailable.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblavailable.setBounds(60, 320, 120, 30);
        add(lblavailable);

        String availableOptions[]={"Available","Busy"};
        availablecombo=new JComboBox(availableOptions);
        availablecombo.setBounds(200, 320, 150, 30);
        availablecombo.setBackground(Color.WHITE);
        add(availablecombo);

        // LOCATION
        JLabel lbllocation=new JLabel("Location");
        lbllocation.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lbllocation.setBounds(60, 370, 120, 30);
        add(lbllocation);

        tflocation=new JTextField();
        tflocation.setBounds(200, 370, 150, 30);
        add(tflocation);

        // BUTTONS
        add = new JButton("Add Driver");
        add.setBounds(60, 420, 130, 30);
        add.setForeground(Color.WHITE);
        add.setBackground(Color.BLACK);
        add.addActionListener(this);
        add(add);

        cancel = new JButton("Cancel");
        cancel.setBounds(220, 420, 130, 30);
        cancel.setForeground(Color.WHITE);
        cancel.setBackground(Color.BLACK);
        cancel.addActionListener(this);
        add(cancel);

        // IMAGE
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/eleven.jpg"));
        Image i2=i1.getImage().getScaledInstance(450, 300, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);

        JLabel image=new JLabel(i3);
        image.setBounds(400, 70, 450, 300);
        add(image);

        setBounds(300, 150, 950, 520);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == add){
            String name = tfname.getText();
            String age = tfage.getText();
            String gender = (String)gendercombo.getSelectedItem();
            String company = tfcompany.getText();
            String model = tfmodel.getText();
            String available = (String)availablecombo.getSelectedItem();
            String location = tflocation.getText();

            try{
                Conn con = new Conn();
                String str = "insert into driver values('"+name+"','"+age+"','"+gender+"','"+company+"','"+model+"','"+available+"','"+location+"')";
                con.s.executeUpdate(str);
                JOptionPane.showMessageDialog(null, "New Driver Added Successfully");
                setVisible(false);
            }catch(Exception e){
                e.printStackTrace();
            }
        } else {
            setVisible(false);
        }
    }

    public static void main(String args[]){
        new AddDrivers();
    }
}
