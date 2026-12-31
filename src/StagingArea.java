import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;


public class StagingArea {
    private final Map<String, String> staging = new HashMap<>();

    public void add(String dateiname) {

        try {

            String  inhalt = Files.readString(Path.of(dateiname));
            staging.put(dateiname, inhalt);
        } catch (IOException e) {
            System.out.println("Datei nicht lesbar: " + dateiname);
        }

    }


}
