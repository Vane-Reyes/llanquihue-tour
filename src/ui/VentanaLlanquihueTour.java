package ui;

import data.GestorEntidades;

import model.Equipamiento;
import model.Registrable;
import model.Vehiculo;

import javax.swing.*;
import java.awt.*;

//Interfaz gráfica (JFrame) para registrar y visualizar entidades Registrable (Vehiculo y Equipamiento)
public class VentanaLlanquihueTour extends JFrame {
    private final GestorEntidades gestor = new GestorEntidades();

    private final JComboBox<String> tipoEntidad = new JComboBox<>(new String[]{"Vehículo","Equipamiento"});

    private final JTextField campo1 = new JTextField(18);
    private final JTextField campo2 = new JTextField(18);
    private final JTextField campo3 = new JTextField(18);

    private final JLabel etiqueta1 = new JLabel("Tipo:");
    private final JLabel etiqueta2 = new JLabel("Marca:");
    private final JLabel etiqueta3 = new JLabel("Patente o Código:");

    private final JTextArea salida = new JTextArea(12, 48);

    private final JButton agregar = new JButton("Registrar");
    private final JButton listar = new JButton("Ver Resumen");

    public VentanaLlanquihueTour() {
        super("Llanquihue Tour");setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel contenido = new JPanel(new BorderLayout(10,10));
        contenido.setBorder(BorderFactory.createEmptyBorder(16,16,16,16));
        setContentPane(contenido);

        JPanel formulario = new JPanel(new GridLayout(4,2,8,8));
        formulario.setBorder(BorderFactory.createTitledBorder("Nueva entidad"));
        formulario.add(new JLabel("Tipo:"));
        formulario.add(tipoEntidad);
        formulario.add(etiqueta1);
        formulario.add(campo1);
        formulario.add(etiqueta2);
        formulario.add(campo2);
        formulario.add(etiqueta3);
        formulario.add(campo3);

        contenido.add(formulario, BorderLayout.NORTH);

        salida.setEditable(false);
        contenido.add(new JScrollPane(salida), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();
        panelBotones.add(agregar);
        panelBotones.add(listar);
        contenido.add(panelBotones, BorderLayout.SOUTH);

        pack();

        //Cambia las etiquetas y limpia los campos según el tipo seleccionado en el combo
        tipoEntidad.addActionListener(e -> {
            String seleccion = (String) tipoEntidad.getSelectedItem();
            if (seleccion.equals("Equipamiento")){
                etiqueta1.setText("Nombre:");
                etiqueta2.setText("Cantidad:");
                etiqueta3.setText("Estado:");
            }else {
                etiqueta1.setText("Tipo:");
                etiqueta2.setText("Marca:");
                etiqueta3.setText("Patente o Código:");
            }
            campo1.setText("");
            campo2.setText("");
            campo3.setText("");
        });

        //Crea la entidad según el tipo seleccionado y la agrega al gestor
        agregar.addActionListener(e -> {
            try {
                String seleccion = (String) tipoEntidad.getSelectedItem();
                Registrable nuevo;
                if (seleccion.equals("Vehículo")){
                    nuevo = new Vehiculo(campo1.getText(), campo2.getText(), campo3.getText());
                }else {
                    nuevo = new Equipamiento(campo1.getText(), Integer.parseInt(campo2.getText()), campo3.getText());
                }
                gestor.agregar(nuevo);
                JOptionPane.showMessageDialog(this, "Registro agregado correctamente.");
            }catch (IllegalArgumentException ex){
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        //Muestra el resumen de lo registrado: por consola (con instanceof) y en la ventana (con toString)
        listar.addActionListener(e -> {
    salida.setText("");
    gestor.mostrarRegistro();
    for (Registrable r : gestor.getRegistros()){
        salida.append(r.toString() + "\n\n");
    }
});
    }
}
