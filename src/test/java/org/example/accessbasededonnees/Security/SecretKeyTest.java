package org.example.accessbasededonnees.Security;
import org.example.accessbasededonnees.util.SecretKeyValidation;
import org.junit.jupiter.api.Test;
import java.security.SecureRandom;
import java.util.Base64;

public class SecretKeyTest {

    @Test
    public void isValidSecretKey(){
        SecretKeyValidation secretKeyValidation = new SecretKeyValidation();
        SecureRandom secureRandom = new SecureRandom();
        byte[] keyBytes = new byte[32];
        secureRandom.nextBytes(keyBytes);
        String theSecretKey =  Base64.getEncoder().encodeToString(keyBytes);
        secretKeyValidation.isValidSecretKey(theSecretKey) ;
    }
}
