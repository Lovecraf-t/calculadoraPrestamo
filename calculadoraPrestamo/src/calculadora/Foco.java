package calculadora;

import javax.swing.*;
import java.awt.event.*;

public class Foco extends FocusAdapter {
    public void focusGained(FocusEvent e){
        JTextField t = (JTextField) e.getSource();
        t.selectAll();
    }
}
