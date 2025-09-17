import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class SumaGUI {
    private JFrame f;
    private JPanel pan1, pan2, pan3;
    private JTextField tfNum1, tfNum2, tfResultado;
    private JLabel lblInstruccion, lblNum1, lblNum2, lblR;
    private JButton btSalir, btCalcular;

    public SumaGUI() {
        f = new JFrame("Suma de dos números");
        pan1 = new JPanel();
        pan2 = new JPanel();
        pan3 = new JPanel();

        lblInstruccion = new JLabel("<html>Instrucciones: Ingrese los números a sumar en los cuadros de texto. Posteriormente de clic en el botón Sumar.</html>");
        lblNum1 = new JLabel("Primer número:");
        lblNum2 = new JLabel("Segundo número:");
        lblR = new JLabel("Resultado:");

        tfNum1 = new JTextField(5);
        tfNum2 = new JTextField(5);
        tfResultado = new JTextField(8);
        tfResultado.setEditable(false);

        btCalcular = new JButton("Calcular");
        btSalir = new JButton("Salir");

        
        btCalcular.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double num1 = Double.parseDouble(tfNum1.getText());
                    double num2 = Double.parseDouble(tfNum2.getText());
                    double suma = num1 + num2;
                    tfResultado.setText(String.valueOf(suma));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(f, "Ingrese números válidos", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btSalir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }

    public void acomodarEnFrame() {
        pan1.setLayout(new GridLayout(3, 2, 5, 5));
        pan1.add(lblNum1);
        pan1.add(tfNum1);
        pan1.add(lblNum2);
        pan1.add(tfNum2);
        pan1.add(lblR);
        pan1.add(tfResultado);

        pan2.add(lblInstruccion);

        pan3.setLayout(new GridLayout(1, 2, 5, 5));
        pan3.add(btCalcular);
        pan3.add(btSalir);

        f.setLayout(new BorderLayout(10, 10));
        f.add(pan2, BorderLayout.NORTH);
        f.add(pan1, BorderLayout.CENTER);
        f.add(pan3, BorderLayout.SOUTH);

        f.setSize(400, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }

    public static void main(String[] args) {
        SumaGUI VentanaSuma = new SumaGUI();
        VentanaSuma.acomodarEnFrame();
    }
}
