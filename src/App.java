public class App {
    public static void main(String[] args) throws Exception {
        Anfibio anfibio = new Anfibio();

        System.out.print("Introduzca el tipo de anfibio: ");
        String tipo = System.console().readLine();

        if (!anfibio.existe(tipo)) {
            System.out.println("Ese tipo de anfibio no existe.");
        }else{
            System.out.println("Hábitat: " + anfibio.getHabitat(tipo));
            System.out.println("Alimentación: " + anfibio.getAlimentacion(tipo));
        }
    }
}
