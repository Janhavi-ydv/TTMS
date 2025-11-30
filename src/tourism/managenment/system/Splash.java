
package tourism.managenment.system;
import javax.swing.*;
import java.awt.*;


public class Splash extends JFrame implements Runnable
{
    Thread th;
        
    Splash()
    {
        setSize(1200,600);
        setLocationRelativeTo(null);
        setUndecorated(true);
        //setLayout(null);
        
        
        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icons/splash2.jpeg"));
        Image i2= i1.getImage().getScaledInstance(1200,600,Image.SCALE_SMOOTH);
        ImageIcon i3= new ImageIcon(i2);
        
        JLabel lbl1= new JLabel(i3);
        add(lbl1);
        
        
        setVisible(true);
        th= new Thread(this);
        th.start();
        
    }
    
    public void run()
    {
        try
        {
            Thread.sleep(5000);
            new Login_common().setVisible(true);
            setVisible(false);
            
        }catch(Exception e)
        {
            System.out.println(e);
        }
        
    }
        
    public static void main(String[] args)
    {
       Splash frame= new Splash();
       int x=1;
       for(int i=1;i<=500; x+=7,i+=6)
       {
          frame.setLocation(770-(x+i)/2,400-(i/2));
           frame.setSize(i*2,i);
           try{
               Thread.sleep(15);
           }
           catch(Exception e)
           {
               
           }
       }
           
        
    }
}
