package calculadora.vista;

import calculadora.servicio.CalculadoraServicio;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class VistaCalculadora extends JFrame {

    private JTextField campo1;
    private JTextField campo2;
    private JLabel resultado;
    private CalculadoraServicio servicio;

    public VistaCalculadora() {
        servicio = new CalculadoraServicio();

        setTitle("Calculadora Avanzada");
        setSize(450, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(30, 30, 60));
        setLayout(new GridLayout(8, 2, 10, 10));

        campo1 = new JTextField();
        campo2 = new JTextField();
        resultado = new JLabel("Resultado: ");
        resultado.setForeground(Color.WHITE);

        JButton btnSumar = crearBoton("Sumar");
        JButton btnRestar = crearBoton("Restar");
        JButton btnMultiplicar = crearBoton("Multiplicar");
        JButton btnDividir = crearBoton("Dividir");
        JButton btnPotencia = crearBoton("Potencia");
        JButton btnRaiz = crearBoton("Raíz");
        JButton btnLog = crearBoton("Log10");

        add(new JLabel("Número 1:")).setForeground(Color.WHITE);
        add(campo1);
        add(new JLabel("Número 2:")).setForeground(Color.WHITE);
        add(campo2);

        add(btnSumar);
        add(btnRestar);
        add(btnMultiplicar);
        add(btnDividir);
        add(btnPotencia);
        add(btnRaiz);
        add(btnLog);
        add(resultado);

        btnSumar.addActionListener(e -> operar("sumar"));
        btnRestar.addActionListener(e -> operar("restar"));
        btnMultiplicar.addActionListener(e -> operar("multiplicar"));
        btnDividir.addActionListener(e -> operar("dividir"));
        btnPotencia.addActionListener(e -> operar("potencia"));
        btnRaiz.addActionListener(e -> operar("raiz"));
        btnLog.addActionListener(e -> operar("log"));
    }

    private JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setBackground(new Color(70,130,180));
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        return boton;
    }

    private void operar(String tipo) {
        try {
            double n1 = Double.parseDouble(campo1.getText());
            double n2 = campo2.getText().isEmpty() ? 0 : Double.parseDouble(campo2.getText());
            double res = 0;

            switch (tipo) {
                case "sumar": res = servicio.sumar(n1, n2); break;
                case "restar": res = servicio.restar(n1, n2); break;
                case "multiplicar": res = servicio.multiplicar(n1, n2); break;
                case "dividir": res = servicio.dividir(n1, n2); break;
                case "potencia": res = servicio.potencia(n1, n2); break;
                case "raiz": res = servicio.raiz(n1); break;
                case "log": res = servicio.logaritmo(n1); break;
            }

            resultado.setText("Resultado: " + res);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
