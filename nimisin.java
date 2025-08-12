import java.util.HashMap;

class Nimisin {
    public static void main(String[] args) {
     
        int syllableCount = syllableCount();
        StringBuilder nimisin = new StringBuilder();
        if (startWithVowel() == true) {
            nimisin.append(pickAVowel());
            syllableCount--;
        }
        for (int i = 0; i < syllableCount; i++) {
            String syl = createSyllable(pickAConsonant(), pickAVowel());
            if (endWithN() == true) {
                nimisin.append("n");
            }
            if (isBannedSyllable(syl) == true) {
                syl = "";
                i--;
                continue;
            }
            if (syl.equals("ti")) {
                syl = "si";
            }
            nimisin.append(syl);
        }
        removeDoubleN(nimisin);
        removeInitialNIfBeforeConsonant(nimisin);
        kijetesantakalu(nimisin);
        System.out.println(nimisin.toString());
    }

    public static int getRandom(int min, int max) {
        int range = (max - min) + 1;
        int random = (int) ((range * Math.random()) + min);
        return random;
    }

    public static boolean startWithVowel() {
        if (getRandom(1, 5) == 1) {
            return true;
        }
        return false;
    }

    public static boolean endWithN() {
        if (getRandom(1, 6) == 1) {
            return true;
        }
        return false;
    }

    public static char pickAConsonant() {
        HashMap<Integer, Character> consonants = new HashMap<>();
        char[] consList = {'j', 'k', 'l', 'n', 'm', 'p', 't', 'w'};
        for (int i = 0; i < consList.length; i++) {
            consonants.put(i + 1, consList[i]);
        }
        return consonants.get(getRandom(1, consList.length));
    }

    public static char pickAVowel() {
        HashMap<Integer, Character> vowels = new HashMap<>();
        char[] vowelList = {'a', 'e', 'i', 'o', 'u'};
        for (int i = 0; i < vowelList.length; i++) {
            vowels.put(i + 1, vowelList[i]);
        }
        return vowels.get(getRandom(1, vowelList.length));
    }

    public static int syllableCount() {
        int percentOfTime = getRandom(1, 100);
        int syllables = 0;
        if (percentOfTime < 80) {
            syllables += getRandom(1,3);
        } else if (80 < percentOfTime && percentOfTime < 95) {
            syllables += getRandom(1, 30);
        } else {
            syllables += getRandom(1, 50);
        }
        return syllables;
    }

    public static String createSyllable(char consonant, char vowel) {
        StringBuilder syl = new StringBuilder();
        syl.append(consonant);
        syl.append(vowel);
        return syl.toString();
    }

    public static boolean isBannedSyllable(String syllable) {
        if (syllable.equals("wo") || syllable.equals("wu") || syllable.equals("ji")) {
            return true;
        }
        return false;
    }

    public static StringBuilder removeDoubleN(StringBuilder nimisin) {
        for (int i = 1; i < nimisin.length(); i++) {
            char currentLetter = nimisin.charAt(i);
            char previousLetter = nimisin.charAt(i - 1);
            if (currentLetter == 'n' && previousLetter == 'n') {
                nimisin.deleteCharAt(i);
                i--;
            }
        }
        return nimisin;
    }

    public static StringBuilder removeInitialNIfBeforeConsonant(StringBuilder nimisin) {
        if (nimisin.length() < 2) return nimisin;

        String vowels = "aeiou";
        char firstLetter = nimisin.charAt(0);
        char secondLetter = nimisin.charAt(1);
        if (firstLetter == 'n' && vowels.indexOf(secondLetter) == -1) {
            nimisin.deleteCharAt(0);
        }
        return nimisin;
    }
    public static StringBuilder kijetesantakalu(StringBuilder nimisin) {
        if (getRandom(1, 100) == 1) {
            nimisin.setLength(0);
            nimisin.append("kijetesantakalu");
        }
        return nimisin;
    }
}
