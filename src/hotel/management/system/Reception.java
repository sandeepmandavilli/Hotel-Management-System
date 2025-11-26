
package hotel.management.system;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class Reception extends JFrame implements ActionListener{
    JButton newCustomer,rooms,
            department,allEmployees,managerInfo,
            customers,searchRoom,update,roomStatus,
            pickup,checkOut,logout;
    Reception(){
        setBounds(350,200,800,570);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        newCustomer=new JButton("New Customer Form");
        newCustomer.setBounds(10,30,200,30);
        newCustomer.setBackground(Color.LIGHT_GRAY);
        newCustomer.setForeground(Color.BLUE);
        newCustomer.addActionListener(this);
        add(newCustomer);
        
         rooms=new JButton("Rooms");
        rooms.setBounds(10,70,200,30);
        rooms.setBackground(Color.LIGHT_GRAY);
        rooms.setForeground(Color.BLUE);
        rooms.addActionListener(this);
        add(rooms);
        
        department=new JButton("Department");
        department.setBounds(10,110,200,30);
        department.setBackground(Color.LIGHT_GRAY);
        department.setForeground(Color.BLUE);
        department.addActionListener(this);

        add(department);
        
         allEmployees=new JButton("All Employees");
        allEmployees.setBounds(10,150,200,30);
        allEmployees.setBackground(Color.LIGHT_GRAY);
        allEmployees.setForeground(Color.BLUE);
        allEmployees.addActionListener(this);
        add(allEmployees);
        
         customers=new JButton("Customer Info");
        customers.setBounds(10,190,200,30);
        customers.setBackground(Color.LIGHT_GRAY);
        customers.setForeground(Color.BLUE);
        customers.addActionListener(this);
        add(customers);
        
         managerInfo=new JButton("Manager Info");
        managerInfo.setBounds(10,230,200,30);
        managerInfo.setBackground(Color.LIGHT_GRAY);
        managerInfo.setForeground(Color.BLUE);
        managerInfo.addActionListener(this);
        add(managerInfo);
        
         checkOut=new JButton("Ckeckout Info");
        checkOut.setBounds(10,270,200,30);
        checkOut.setBackground(Color.LIGHT_GRAY);
        checkOut.setForeground(Color.BLUE);
        checkOut.addActionListener(this);
        add(checkOut);
        
         update=new JButton("Update Status");
        update.setBounds(10,310,200,30);
        update.setBackground(Color.LIGHT_GRAY);
        update.setForeground(Color.BLUE);
        update.addActionListener(this);
        add(update);
        
         roomStatus=new JButton("Update Room Status");
        roomStatus.setBounds(10,350,200,30);
        roomStatus.setBackground(Color.LIGHT_GRAY);
        roomStatus.setForeground(Color.BLUE);
        roomStatus.addActionListener(this);
        add(roomStatus);
        
        pickup=new JButton("Pickup Service");
        pickup.setBounds(10,390,200,30);
        pickup.setBackground(Color.LIGHT_GRAY);
        pickup.setForeground(Color.BLUE);
        pickup.addActionListener(this);
        add(pickup);
        
         searchRoom=new JButton("Search Room");
        searchRoom.setBounds(10,430,200,30);
        searchRoom.setBackground(Color.LIGHT_GRAY);
        searchRoom.setForeground(Color.BLUE);
        searchRoom.addActionListener(this);
        add(searchRoom);
        
         logout=new JButton("Logout");
        logout.setBounds(10,470,200,30);
        logout.setBackground(Color.LIGHT_GRAY);
        logout.setForeground(Color.BLUE);
        logout.addActionListener(this);
        add(logout);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/fourth.jpg"));
        JLabel image=new JLabel(i1);
        image.setBounds(250,30,500,470);
        add(image);
        
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==newCustomer){
            setVisible(false);
            new AddCustomer();
        }
        else if(ae.getSource()==rooms){
            setVisible(false);
            new Room();
        }
        else if(ae.getSource()==department){
            setVisible(false);
            new Department();
        }
        else if(ae.getSource()==allEmployees){
            setVisible(false);
            new EmployeeInfo();
        }
        else if(ae.getSource()==managerInfo){
            setVisible(false);
            new ManagerInfo();
        }
        else if(ae.getSource()==customers){
            setVisible(false);
            new CustomerInfo();
        }
        else if(ae.getSource()==searchRoom){
            setVisible(false);
            new SearchRoom();
        }
        else if(ae.getSource()==update){
            setVisible(false);
            new UpdateCheck();
        }
        else if(ae.getSource()==roomStatus){
            setVisible(false);
            new UpdateRoom();
        }
        else if(ae.getSource()==pickup){
            setVisible(false);
            new Pickup();
        }
        else if(ae.getSource()==checkOut){
            setVisible(false);
            new Checkout();
        }
        else if(ae.getSource()==logout){
            setVisible(false);
            System.exit(0);
        }
    }
    public static void main (String args[]){
        new Reception();
    }
}
