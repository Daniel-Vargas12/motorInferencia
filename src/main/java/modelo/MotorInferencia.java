/**
 *
 * @author joanv
 */

package modelo;
import java.util.*;

public class MotorInferencia {
    private List<Regla> reglas;
    private Set<String> hechos;
    private Set<String> visitados;

    public MotorInferencia(List<Regla> reglas, Set<String> hechos) {
        this.reglas = reglas;
        this.hechos = hechos;
        this.visitados = new HashSet<>();
    }

    public boolean probar(String meta) {
        System.out.println("\n¿Puedo probar que " + meta + "?");

        // Si ya está en los hechos
        if (hechos.contains(meta)) {
            System.out.println("✔ Hecho conocido: " + meta);
            return true;
        }

        // Evitar ciclos
        if (visitados.contains(meta)) {
            System.out.println("⚠ Evitando ciclo con " + meta);
            return false;
        }
        visitados.add(meta);

        // Buscar reglas aplicables
        for (Regla regla : reglas) {
            if (regla.puedeAplicarse(meta)) {
                System.out.println("Intentando aplicar: " + regla);
                boolean todasVerdaderas = true;

                for (String condicion : regla.getCondiciones()) {
                    if (!probar(condicion)) {
                        todasVerdaderas = false;
                        break;
                    }
                }

                if (todasVerdaderas) {
                    System.out.println("✅ Regla aplicada con éxito: " + regla);
                    hechos.add(meta);
                    return true;
                }
            }
        }

        System.out.println("❌ No se pudo probar: " + meta);
        return false;
    }

    public Set<String> getHechos() {
        return hechos;
    }
}
