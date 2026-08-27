package prueba5;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class main extends JFrame implements ActionListener {

    JTextField txtRuta;
    JTextField txtBusqueda;
    JTextArea txtResultado;
    JButton btnContar;
    JButton btnBuscar;

    public main() {
        setTitle("Buscador de archivos");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelDatos = new JPanel();
        panelDatos.setLayout(new FlowLayout(FlowLayout.LEFT));

        panelDatos.add(new JLabel("Raiz del directorio:"));
        txtRuta = new JTextField(20);
        panelDatos.add(txtRuta);

        btnContar = new JButton("Contar");
        btnContar.addActionListener(this);
        panelDatos.add(btnContar);

        panelDatos.add(new JLabel("Buscar:"));
        txtBusqueda = new JTextField(12);
        panelDatos.add(txtBusqueda);

        btnBuscar = new JButton("Buscar");
        btnBuscar.addActionListener(this);
        panelDatos.add(btnBuscar);

        txtResultado = new JTextArea();
        txtResultado.setEditable(false);

        add(panelDatos, "North");
        add(new JScrollPane(txtResultado), "Center");

        setVisible(true);
    }
    
    public static void main(String[] args) {
        new main();
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnContar) {
            contar();
        } else if (e.getSource() == btnBuscar) {
            buscar();
        }
    }

    private File valido() {
        File ruta = new File(txtRuta.getText());
        if (!ruta.exists() || !ruta.isDirectory()) {
            JOptionPane.showMessageDialog(this, "La ruta ingresada no existe o no es directorio",
                    "Ruta invalida", JOptionPane.ERROR_MESSAGE);
            return null;
        }
        return ruta;
    }

    public void contar() {
        File ruta = valido();
        if (ruta == null) {
            return;
        }

        BusquedaArchivos buscar = new BusquedaArchivos();
        buscar.contar(ruta);

        String salida = "Conteo por extension: \n";
        salida += buscar.genResumen();

        txtResultado.setText(salida);
    }

    public void buscar() {
        File ruta = valido();
        if (ruta == null) {
            return;
        }

        String texto = txtBusqueda.getText();

        BusquedaArchivos buscar = new BusquedaArchivos();
        ArrayList<String> resultados = new ArrayList<>();
        buscar.buscar(ruta, texto, resultados);

        String salida = "Busqueda: " + texto + "\n";
        int cantidad=0;
        if (buscar.isEncontro()) {
            for (String string : resultados) {
                salida += string + "\n";
                cantidad++;
            }
        } else {
            salida += "No se encontraron archivos que coincidan con los criterios.\n";
        }

        String c = "Se encontraron " + cantidad + " que cumplan con los requisitos\n";
        txtResultado.setText(c +  salida);
    }
}
