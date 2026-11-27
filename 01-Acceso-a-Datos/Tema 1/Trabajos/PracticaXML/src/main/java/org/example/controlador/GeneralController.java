package org.example.controlador;

import org.example.model.Comunidad;
import org.example.model.Provincia;
import org.example.model.Sexo;

import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;

public class GeneralController {

    private static final Path RUTA_XML = Path.of("fichero_xml_poblacion_comunidades.xml");
    private static final String MI_PROVINCIA = "Madrid";

    private final List<Comunidad> comunidades;

    public GeneralController() {
        this.comunidades = new XMLController().lecturaXML(RUTA_XML);
        if (comunidades.isEmpty()) {
            System.out.println("No se han podido cargar las comunidades del XML.");
        }
    }

    // 1. Población total de España (suma de las comunidades)
    public void mostrarPoblacionTotal() {
        if (comunidades.isEmpty()) {
            return;
        }
        System.out.printf("1. Población total de España: %,d habitantes%n", poblacionTotalEspana());
    }

    // 2. Comunidad con más y con menos población
    public void mostrarComunidadesExtremas() {
        if (comunidades.isEmpty()) {
            return;
        }

        Comunidad masPoblada = comunidades.stream()
                .max(Comparator.comparingLong(Comunidad::getPoblacionTotal))
                .orElseThrow();
        Comunidad menosPoblada = comunidades.stream()
                .min(Comparator.comparingLong(Comunidad::getPoblacionTotal))
                .orElseThrow();

        System.out.printf("2. Comunidad con más población: %s (%,d habitantes)%n",
                masPoblada.getNombre(), masPoblada.getPoblacionTotal());
        System.out.printf("   Comunidad con menos población: %s (%,d habitantes)%n",
                menosPoblada.getNombre(), menosPoblada.getPoblacionTotal());
    }

    // 3. Población y desglose por sexo de mi provincia
    public void mostrarProvincia() {
        if (comunidades.isEmpty()) {
            return;
        }

        Provincia miProvincia = buscarProvincia(MI_PROVINCIA);
        if (miProvincia == null) {
            System.out.printf("3. No se ha encontrado la provincia \"%s\" en el XML.%n", MI_PROVINCIA);
            return;
        }

        Sexo sexoProvincia = miProvincia.getSexo();
        System.out.printf("3. Provincia de %s: %,d habitantes%n",
                miProvincia.getNombre(), miProvincia.getPoblacionProvincia());
        if (sexoProvincia != null) {
            System.out.printf("   Hombres: %,d | Mujeres: %,d%n",
                    sexoProvincia.getMasculino(), sexoProvincia.getFemenino());
        }
    }

    // 4. Porcentaje de mujeres sobre el total nacional
    public void mostrarPorcentajeMujeres() {
        if (comunidades.isEmpty()) {
            return;
        }

        long totalMujeres = comunidades.stream()
                .filter(c -> c.getGenero() != null)
                .mapToLong(c -> c.getGenero().getFemenino())
                .sum();
        long poblacionEspana = poblacionTotalEspana();
        double porcentajeMujeres = poblacionEspana == 0
                ? 0
                : totalMujeres * 100.0 / poblacionEspana;

        System.out.printf("4. Porcentaje de mujeres sobre el total nacional: %.2f%% (%,d mujeres)%n",
                porcentajeMujeres, totalMujeres);
    }

    private long poblacionTotalEspana() {
        return comunidades.stream()
                .mapToLong(Comunidad::getPoblacionTotal)
                .sum();
    }

    private Provincia buscarProvincia(String nombre) {
        for (Comunidad comunidad : comunidades) {
            if (comunidad.getProvincias() == null) {
                continue;
            }
            for (Provincia provincia : comunidad.getProvincias()) {
                if (nombre.equalsIgnoreCase(provincia.getNombre())) {
                    return provincia;
                }
            }
        }
        return null;
    }
}
