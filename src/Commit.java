import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.HexFormat;

public class Commit {
    private final String message;
    private final Instant timestamp;
    private final Commit parent;
    private final String id;


    public Commit(String message, Commit parent) {
        this.message = message;
        this.timestamp = Instant.now();
        this.parent = parent;
        this.id = berechneId();
    }

    public Commit getParent() {
        return parent;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getMessage() {
        return message;
    }

    public String getId() {
        return id;
    }

    private String berechneId() {
        StringBuffer sb = new StringBuffer();
        sb.append(String.valueOf(timestamp));
        sb.append(message);
        if(parent != null){
            sb.append(parent.getId());
        }
        try{
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] bytes = sb.toString().getBytes(StandardCharsets.UTF_8);
            byte[] hash = md.digest(bytes);

            return HexFormat.of().formatHex(hash);

        }catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-1 nicht verfügbar", e);
        }


    }
    @Override
    public String toString() {
        return id.substring(0, 7) + " " + message;
    }
}
