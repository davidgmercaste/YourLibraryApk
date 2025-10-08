
package Exe;

import static Exe.loginprincipal.despliegue;
import Utils.DaoFactory;
import com.formdev.flatlaf.intellijthemes.FlatGradiantoNatureGreenIJTheme;
import interfaces.DAOUsers;
import java.awt.BorderLayout;
import javax.swing.JPanel;

public class MAIN {

    public static void ShowJPanel (JPanel pl){
        pl.setSize(1044, 640);
        pl.setLocation(0, 0);
        
        despliegue.removeAll();
        despliegue.add(pl, BorderLayout.CENTER);
        despliegue.revalidate();
        despliegue.repaint();
    }
    
    public static void main(String args[]) {

        DaoFactory.init("http://localhost:8080", true);
        

        FlatGradiantoNatureGreenIJTheme.setup();
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new loginprincipal().setVisible(true);
            }
        });
        
    }
}   

