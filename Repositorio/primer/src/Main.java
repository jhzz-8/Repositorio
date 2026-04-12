import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        Veterinario mascota = new Veterinario();

        JTextField nombre = new JTextField(20);
        JTextField especie = new JTextField(20);
        JTextField raza = new JTextField(20);
        JTextField edad = new JTextField(20);
        JTextField id = new JTextField(20);
        JTextField nombrePropietario = new JTextField(20);
        JTextField numeroPropietario = new JTextField(20);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(new JLabel("Nombre:"));
        panel.add(nombre);

        panel.add(new JLabel("Especie:"));
        panel.add(especie);

        panel.add(new JLabel("Raza:"));
        panel.add(raza);

        panel.add(new JLabel("Edad:"));
        panel.add(edad);

        panel.add(new JLabel("ID:"));
        panel.add(id);

        panel.add(new JLabel("Propietario:"));
        panel.add(nombrePropietario);

        panel.add(new JLabel("Contacto:"));
        panel.add(numeroPropietario);


        int opcion = JOptionPane.showConfirmDialog(
                null,
                panel,
                "Datos sobre la Mascota:",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (opcion == JOptionPane.OK_OPTION) {
            try {
                mascota.setNombre(nombre.getText());
                mascota.setEspecie(especie.getText());
                mascota.setRaza(raza.getText());
                mascota.setEdad(Integer.parseInt(edad.getText()));
                mascota.setId(Integer.parseInt(id.getText()));
                mascota.setNombrePropietario(nombrePropietario.getText());
                mascota.setNumeroPropietario(Long.parseLong(numeroPropietario.getText()));

                JOptionPane.showMessageDialog(null, mascota.toString());

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                        "Error: Edad, ID y Contacto deben ser números.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}