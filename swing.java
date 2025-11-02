import javax.swing.*;
 
class frameinfo{
 
    public frameinfo(){
     
       JFrame j = new JFrame("User Form");
     
       j.setSize(1000,800);
     
       j.setVisible(true);  
       j.setLayout(null);
 
JButton Back = new JButton("return");
Back.setBounds(650,250,100,40);
j.add(Back);
 
JButton Login = new JButton("Login");
Login.setBounds(540,250,100,40);
j.add(Login);
 
JLabel L1 = new JLabel("Login");
L1.setBounds(100,100,100,40);
j.add(L1);
 
JLabel L2 = new JLabel("Username");
L2.setBounds(90,150,100,40);
j.add(L2);
 
JLabel L3 = new JLabel("Password");
L3.setBounds(90,200,100,40);
j.add(L3);
 
JTextField text1 = new JTextField();
text1.setBounds(150,150,600,40);
j.add(text1);
 
JPasswordField pass1 = new JPasswordField();
pass1.setBounds(150,200,600,40);
j.add(pass1);
 
    
 
 
    }
}
 
class swing{
    public static void main(String[]args){
       frameinfo f1 = new frameinfo();
     
    }
}