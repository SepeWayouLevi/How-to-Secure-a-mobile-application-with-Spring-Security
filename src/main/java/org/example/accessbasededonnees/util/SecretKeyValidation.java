package org.example.accessbasededonnees.util;
import java.util.List;

public class SecretKeyValidation {

    /**
     * A validation method for a randomly generated 32-bit secret key.
     */
    public boolean isValidSecretKey(String secretKey){
        CharacterMatching characterMatching = new CharacterMatching();
        int secretKeyLength =  secretKey.length();
        String specialSymbol = "=";
        List<String> penultimateCharacters = List.of("A","E", "I", "M", "Q", "U", "Y", "c", "g", "k", "o", "s", "w", "0", "4", "8");
        String secretKeyPenultimateCharacter = String.valueOf(secretKey.charAt(secretKeyLength-2));
            if (
                    !characterMatching.containsWhiteSpace(secretKey)
                    &&  penultimateCharacters.contains(secretKeyPenultimateCharacter)
                    && secretKeyLength == 44
                    && !characterMatching.containsOnlyOneLetter(secretKey)
                    &&  secretKey.endsWith(specialSymbol)
            ) {
                return true;
            } else {
                throw new IllegalArgumentException("You provide an invalid secret key");
            }

    }
}
