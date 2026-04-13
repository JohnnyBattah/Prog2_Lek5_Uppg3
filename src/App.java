import java.util.HashMap;
import java.util.Map;

void main(){
    Map<String, Vara> varuregister = new HashMap<>();

    // Sortiment
    varuregister.put("kaffe", new Vara("Kaffe", 25.0, 5));
    varuregister.put("bulle", new Vara("Bulle", 20.0, 5));
    varuregister.put("läsk", new Vara("Läsk", 15.0, 3));
    varuregister.put("glass", new Vara("Glass", 10.0, 3));
    varuregister.put("godispåsar", new Vara("Godispåsar", 10.0, 3));
    IO.println("-------------------------");
    boolean kör = true;

    while (kör) {
        IO.println("\nKiosks varuregister: ");
        IO.print(varuregister);
        IO.println("\n----------------------------");

        String namn = IO.readln("ANGE SÅLD VARA (tom för avslut): ").toLowerCase();

        if (namn.isBlank()) {
            kör = false;
            break;
        }
        Vara vara = varuregister.get(namn);
        String val = "";
        if (!vara.sälj()) {
            val = IO.readln("Varan är slut, vill du köpa in mer ja/nej: ");
            if (val.equalsIgnoreCase("ja")) {
                int antal = Integer.parseInt(IO.readln("ange antal (1-5): "));
                vara.köp_in(antal);    
            }
        }
        
    }

}
