package calculadora;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
/**
 *
 * @author jojo
 */
public class Ventana extends JFrame  {
    GridBagConstraints gbc;
    JLabel monto, tasa, periodo, pago;
    JTextField campoMonto, campoTasa, campoPeriodo, campoPago;
    JButton botonCalcular, botonBorrar, botonCerrar;
    
    public Ventana() {
        this.setSize(400, 200);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        Container c = this.getContentPane();
        c.setLayout(new GridBagLayout());
        gbc = new GridBagConstraints();
        this.setResizable(false);
        
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        
        DecimalFormat f = new DecimalFormat("#0.00; #-0.00");
        
        monto = new JLabel("Monto:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        c.add(monto, gbc);
        
        tasa = new JLabel("%Tasa:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        c.add(tasa, gbc);
        
        periodo = new JLabel("Periodo:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        c.add(periodo, gbc);
        
        pago = new JLabel("Pago:");
        gbc.gridx = 0;
        gbc.gridy = 3;
        c.add(pago, gbc);
        
        campoMonto = new JTextField(10);
        gbc.gridx = 1;
        gbc.gridy = 0;
        c.add(campoMonto, gbc);
        campoMonto.requestFocus();
        
        
        campoTasa = new JTextField(10);
        gbc.gridx = 1;
        gbc.gridy = 1;
        c.add(campoTasa, gbc);
        
        
        campoPeriodo = new JTextField(10);
        gbc.gridx = 1;
        gbc.gridy = 2;
        c.add(campoPeriodo, gbc);
        
        
        campoPago = new JTextField(10);
        gbc.gridx = 1;
        gbc.gridy = 3;
        c.add(campoPago, gbc);
        
        botonCalcular = new JButton("Calcular");
        gbc.gridx = 0;
        gbc.gridy =4;
        c.add(botonCalcular, gbc);
        
        botonCalcular.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e) {
                    double monto = Double.parseDouble(campoMonto.getText());
                    double tasa = Double.parseDouble(campoTasa.getText());
                    double periodo = Double.parseDouble(campoPeriodo.getText());
                    double interes = tasa * monto / 100;
                    double pago = (monto + interes) / periodo;
                    campoPago.setText(""+f.format(pago));
                    campoPago.requestFocus();
                }
        });
        
        botonBorrar = new JButton("Borrar");
        gbc.gridx = 1;
        gbc.gridy = 4;
        c.add(botonBorrar, gbc);
        
        botonBorrar.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                campoMonto.setText("");
                campoTasa.setText("");
                campoPeriodo.setText("");
                campoPago.setText("");
                campoMonto.requestFocus();
            }
        });
        
        botonCerrar = new JButton("Cerrar");
        gbc.gridx = 2;
        gbc.gridy = 4;
        c.add(botonCerrar, gbc);
        
        botonCerrar.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                System.exit(0);
            }
        });
        
        campoMonto.addFocusListener(new Foco());
        campoTasa.addFocusListener(new Foco());
        campoPeriodo.addFocusListener(new Foco());
         campoPago.addFocusListener(new Foco());
         
         asignarFocus(campoMonto, campoTasa);
         asignarFocus(campoTasa, campoPeriodo);
    }
     private void asignarFocus(JTextField t, JTextField t2){
        t.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                t2.requestFocus();
            }
        });
    }
}
