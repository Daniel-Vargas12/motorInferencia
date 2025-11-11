/**
 *
 * @author joanv
 */
package vista;
import java.util.*;

public class Vista {
    private Scanner sc = new Scanner(System.in);

    public Set<String> ingresarHechos() {
        Set<String> hechos = new HashSet<>();
        System.out.println("Ingrese los hechos iniciales (ej: A=V, B=V, C=V):");
        System.out.print("> ");
        String linea = sc.nextLine();
        for (String h : linea.split(",")) {
            hechos.add(h.trim());
        }
        return hechos;
    }

    public List<String> ingresarReglas() {
        List<String> reglasTexto = new ArrayList<>();
        System.out.println("\nIngrese las reglas (formato: condicion1 Y condicion2 => conclusion)");
        System.out.println("Escriba 'fin' cuando termine:");
        while (true) {
            System.out.print("> ");
            String linea = sc.nextLine().trim();
            if (linea.equalsIgnoreCase("fin")) break;
            reglasTexto.add(linea);
        }
        return reglasTexto;
    }

    public String ingresarMeta() {
        System.out.println("\nIngrese la meta a probar (ej: X=V):");
        System.out.print("> ");
        return sc.nextLine().trim();
    }

    public void mostrarResultado(String meta, boolean resultado) {
        System.out.println("\nResultado final: " + meta + " → " + (resultado ? "VERDADERO" : "FALSO"));
    }
}
