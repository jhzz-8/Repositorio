import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Main{
  public static void main(String[] args){
   Taller newTaller = new Taller("19-06", "Tin Marin", "por ahi");

   int opcion = 0;

   while (opcion != 12){
       String menu = " TALLER DEL ABUELO \n"
               + "1. Registrar Cliente\n"
               + "2. Registrar bici\n"
               + "3. Descripcion del problema\n"
               + "4. Asignar Mecanico\n"
               + "5. Cambiar Mecanico\n"
               + "6. orden de lista\n"
               + "7. Repuestos usados\n"
               + "8. Costo total\n"
               + "9. Cambiar de estado\n"
               + "10. Eliminar Cliente\n"
               + "11. Eliminar Bici\n"
               + "12. Salir";

       String entrada = JOptionPane.showInputDialog(null, menu, "Menu", JOptionPane.QUESTION_MESSAGE);
    if (entrada == null){
        break;
    }

    opcion = Integer.parseInt(entrada);

    switch (opcion){
        case 1:
            String cedulareg = JOptionPane.showInputDialog(null, "Identificación: ");
            String nombrereg = JOptionPane.showInputDialog(null, "Nombre: ");
            String telefonoProp = JOptionPane.showInputDialog(null, "Teléfono: ");
            String direccionProp = JOptionPane.showInputDialog(null, "Dirección: ");

            // 1. Pedir la fecha como String
            String fechaStr = JOptionPane.showInputDialog(null, "Fecha de Nacimiento (dd/MM/yyyy): ");

            LocalDate fechaNacimiento = null;

            // 2. Intentar convertir el String a LocalDate
            try {
                DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                fechaNacimiento = LocalDate.parse(fechaStr, formato);
            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(null, "Formato de fecha inválido. Use dd/MM/yyyy");
                break; // Salimos del caso si la fecha es incorrecta
            }

            // 3. Registrar
            if (fechaNacimiento != null) {
                boolean registrado = newTaller.registrarCliente(cedulareg, nombrereg, telefonoProp, direccionProp, fechaNacimiento);
                JOptionPane.showMessageDialog(null, registrado ? "Cliente Registrado correctamente." : "No se pudo registrar el Cliente");
            }
            break;
        case 2:
            String cedulaElim = JOptionPane.showInputDialog("Ingrese la cedula del propietario a eliminar:");

            boolean eliminadoProp = newTaller.eliminarPropietario(cedulaElim);
            JOptionPane.showMessageDialog(null,
                    eliminadoProp ? "Propietario eliminado exitosamente." : "No se encontro el propietario.");
            break;

        case 3:
        case 4:
        case 5:
        case 6:
        case 7:
        case 8:
        case 9:
        case 10:
        case 11:
        case 12:
            JOptionPane.showMessageDialog(null, "saliendo del sistema");

    }

   }
  }
}