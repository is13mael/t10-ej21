import java.util.HashMap;
import java.util.Map;

public class Anfibio {
    private Map<String, String> habitat = new HashMap<>();
    private Map<String, String> alimentacion = new HashMap<>();

    public Anfibio(){
        habitat.put("rana", "En los tópcios y cerca de las zonas húmedas y acuáticas");
        habitat.put("salamandra", "Ecosistemas humedos");
        habitat.put("sapo", "En cualquier sitio salvo el desierto y la Antártida");
        habitat.put("tritón", "América y África");


        alimentacion.put("rana", "Larvas e insectos");
        alimentacion.put("salamandra", "Pequeños crustáceos e insectos");
        alimentacion.put("sapo", "Insectos, lombrices y pequeños roedores");
        alimentacion.put("tritón", "Insectos");

    }

    public boolean existe(String tipo){
        return habitat.containsKey(tipo);
    }

    public String getHabitat(String tipo){
        return habitat.get(tipo);
    }

    public String getAlimentacion(String tipo){
        return alimentacion.get(tipo);
    }
}
