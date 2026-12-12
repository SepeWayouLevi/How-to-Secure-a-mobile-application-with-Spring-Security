package org.example.accessbasededonnees.util;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class CharacterMatching {


    public boolean containsOnlyOneLetter(String theToken) {

        char[] theAlphabet = "abcdefghijklmnopqrstuvwxyz0123456789".toCharArray();
        Stack<String> alphabetCharacter =  new Stack<>();
        for(int i =0 ; i < theAlphabet.length;  i++){
            alphabetCharacter.add(String.valueOf(theAlphabet[i])) ;
        }
        Map<String, Integer> letterOccurrence = new HashMap<>() ;
        while(!alphabetCharacter.isEmpty()){
            Object currentLetter = alphabetCharacter.pop() ;
            int count = 0 ;
            for(int i = 0 ;  i <  theToken.length();  i++){
                if(currentLetter.equals(String.valueOf(theToken.toLowerCase().charAt(i)))){
                    count = count  + 1 ;
                }
            }
            letterOccurrence.put(String.valueOf(currentLetter), count);
        }
        if(letterOccurrence.containsValue(theToken.length()-1)){
            return true;
        }
        return false;
    }

    public boolean containsWhiteSpace(String element){
        String whiteSpace=" ";
        return element.contains(whiteSpace);
    }

}
