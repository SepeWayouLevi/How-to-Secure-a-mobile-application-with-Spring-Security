package org.example.accessbasededonnees.util;

public class EncodingValidation {


    public boolean isValidEncodingFormat(String encodedString){
        CharacterMatching characterMatching = new CharacterMatching() ;
        if(encodedString.length() % 4 == 0 &&  !characterMatching.containsOnlyOneLetter(encodedString)){
            return true;
        }
        return false;
    }
}
