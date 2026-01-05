import javax.swing.*;
import java.awt.*;

public class Ventana extends JFrame {

    private JTextField txtAsistencia;
    private JTextField txtPromedio;
    private JCheckBox chkTrabajos;
    private JButton btnEvaluar;
    private JLabel lblResultado;

    public Ventana() {
        setTitle("Árbol de Decisión - Estudiante");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        panel.add(new JLabel("Asistencia (%):"));
        txtAsistencia = new JTextField();
        panel.add(txtAsistencia);

        panel.add(new JLabel("Promedio final:"));
        txtPromedio = new JTextField();
        panel.add(txtPromedio);

        panel.add(new JLabel("Trabajos entregados:"));
        chkTrabajos = new JCheckBox("Sí");
        panel.add(chkTrabajos);

        JButton btnEvaluar = new JButton("Evaluar");
        panel.add(btnEvaluar);

        lblResultado = new JLabel("");
        lblResultado.setFont(new Font("Arial", Font.BOLD, 13));
        panel.add(lblResultado);

        add(panel);

        btnEvaluar.addActionListener(e -> evaluar());
    }

    private void evaluar() {
        try {
            double asistencia = Double.parseDouble(txtAsistencia.getText());
            double promedio = Double.parseDouble(txtPromedio.getText());
            boolean trabajos = chkTrabajos.isSelected();

            String resultado = ArbolDecision.evaluar(asistencia, promedio, trabajos);

            lblResultado.setText(resultado);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese valores numéricos válidos",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Ventana().setVisible(true);
        });
    }
}
