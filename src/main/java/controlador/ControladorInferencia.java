/**
 *
 * @author joanv
 */
package controlador;
import modelo.*;
import vista.*;
import java.util.*;

public class ControladorInferencia {
    private Vista vista;

    public ControladorInferencia(Vista vista) {
        this.vista = vista;
    }

    public void iniciar() {
        Set<String> hechos = vista.ingresarHechos();
        List<String> reglasTexto = vista.ingresarReglas();
        String meta = vista.ingresarMeta();

        // Convertir las reglas de texto a objetos Regla
        List<Regla> reglas = new ArrayList<>();
        for (String texto : reglasTexto) {
            if (!texto.contains("=>")) continue;
            String[] partes = texto.split("=>");
            String izquierda = partes[0].trim();
            String conclusion = partes[1].trim();

            List<String> condiciones = Arrays.asList(izquierda.split("Y"));
            condiciones.replaceAll(String::trim);

            reglas.add(new Regla(condiciones, conclusion));
        }

        MotorInferencia motor = new MotorInferencia(reglas, hechos);
        boolean resultado = motor.probar(meta);
        vista.mostrarResultado(meta, resultado);
    }
}

