/**
 *
 * @author joanv
 */
package modelo;
import java.util.*;

public class Regla {
    private List<String> condiciones;
    private String conclusion;

    public Regla(List<String> condiciones, String conclusion) {
        this.condiciones = condiciones;
        this.conclusion = conclusion;
    }
//Comprueba si la regla concluye la meta actual
    public boolean puedeAplicarse(String meta) {
        return conclusion.equalsIgnoreCase(meta);
    }

    public List<String> getCondiciones() {
        return condiciones;
    }

    public String getConclusion() {
        return conclusion;
    }

    @Override
    public String toString() {
        return condiciones + " => " + conclusion;
    }
}
