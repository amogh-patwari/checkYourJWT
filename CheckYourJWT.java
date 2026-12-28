import java.util.Base64;
import java.nio.charset.StandardCharsets;

public class CheckYourJWT {
    public static void main(String[] args) {

        // Step 2: check that a token was actually passed in
        if (args.length == 0) {
            System.out.println("No token !!!!");
            return;
        }

        String token = args[0];

        // Step 3: a JWT must have exactly 3 parts — header.payload.signature
        String[] parts = token.split("\\.");

        if (parts.length != 3) {
            System.out.println("Invalid JWT: expected 3 parts, got " + parts.length);
            return;
        }

        // Encoded input
        String headE      = parts[0];
        String payloadE    = parts[1];
        String signaturE   = parts[2];

        // Step 4: decode header and payload from Base64URL into readable JSON
        byte[] headerBytes  = Base64.getUrlDecoder().decode(headE);
        byte[] payloadBytes = Base64.getUrlDecoder().decode(payloadE);

        String headerJson  = new String(headerBytes, StandardCharsets.UTF_8);
        String payloadJson = new String(payloadBytes, StandardCharsets.UTF_8);

        System.out.println();
        System.out.println("Header (decoded):  " + headerJson);
        System.out.println("Payload (decoded): " + payloadJson);
    }
}