import java.io.BufferedReader;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

/**
 * Utils is a class that has multiple system type methods
 * for easier use in fact.
 */
public class Utils {

    Utils() {
    }
    //LIST OF COLORS
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String BLUE = "\u001B[34m";
    public static final String YELLOW = "\u001B[33m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";


    /**
     * use by calling Utils in the class as a variable.
     * example, utils.wait([your number to wait]
     * creates a delay in the console before a # amount of time has passed, then continues
     */
    public void Wait(int millisec) {
        try {
            Thread.sleep(millisec);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private final Set<String> stringYesInputs = new HashSet<>(Arrays.asList(
            "y", "yes", "yeah", "yep", "yup", "sure", "ok", "okay", "confirm", "affirmative", "absolutely",
            "definitely", "certainly", "indeed", "right", "true",
            "ya", "yah", "ye", "yee", "yea", "yay", "yayy", "yae", "yiss", "yis", "yas", "yass", "yasss",
            "yess", "yesss", "yessir", "yesir", "yes mam", "yes maam", "yes man", "yes bro", "yes fam",
            "yuh", "yuup", "yupp", "yuppp", "yaas", "yaaas", "yaaaas", "yaaaa", "yuhh", "yuhhh", "yuhuh",
            "yh", "yhup", "yahp", "yahh", "yepper", "yeppers", "yepperz", "yepz", "yuhuh", "mhm", "mmhmm",
            "mmhm", "uhhuh", "uh huh", "uh-huh", "sure thing", "for sure", "forsure", "fsho", "fosho",
            "fo sho", "bet", "betcha", "you bet", "you betcha", "tru", "truu", "truuu", "rly", "rlly",
            "realy", "really", "okie", "okies", "okayy", "okie dokie", "okie dokey", "okeydokey",
            "okk", "okkk", "okkay", "okkie", "k", "kk", "kkk", "kek", "kayy", "kay", "kayyy", "kaykay",
            "aye", "ay", "ai", "aight", "ight", "ight bet", "indeedy", "surely", "ofc", "of course",
            "course", "naturally", "obviously", "clearly", "yes indeed", "yes please", "pls", "please",
            "yuh fam", "yuh bro", "yuh man", "yuh dude", "yuh dawg", "yes dawg", "yeah dawg", "ok dawg",
            "bet dawg", "for sure dawg", "fo sho dawg", "tru dawg", "aight dawg", "ight dawg", "ye dawg",
            "yah dawg", "ya dawg", "yup dawg", "yessir dawg", "yesir dawg", "right dawg", "indeed dawg",
            "absolutely dawg", "definitely dawg", "certainly dawg", "sure dawg", "okie dawg", "okay dawg",
            "k dawg", "kk dawg", "aye dawg", "ay dawg", "fo sho bro", "bet bro", "tru bro", "tru fam",
            "forreal", "fr", "frfr", "fax", "facts", "real", "realll", "reel", "reel talk", "sayless",
            "say less", "no doubt", "without doubt", "word", "word up", "on god", "ong", "on jaw", "on bro",
            "deadass", "bet bet", "tru tru", "fax dawg", "fr dawg", "real dawg", "sayless dawg", "ong dawg",
            "word dawg", "bet bet dawg", "tru tru dawg", "no doubt dawg", "frfr dawg", "real talk dawg"
            ));

    private final Set<String> stringNoInputs = new HashSet<>(Arrays.asList(
            "n", "no", "nope", "nah", "negative", "never", "decline", "deny", "refuse", "cancel", "false",
            "nha", "naw", "non", "nein", "noo", "nop", "na", "nooo", "nver", "nevre", "nevermind", "deyn",
            "nooooo", "noooooo", "nooooooo", "naah", "naa", "nahh", "nahhh", "nopp", "noppe", "nopeee",
            "nopey", "noes", "noesir", "noz", "nozz", "nuh", "nuuh", "nuu", "nupe", "noep", "noap", "noah",
            "noa", "naugh", "nyet", "nay", "nae", "nahfam", "nahbro", "nvm", "nevah", "nevuh", "nawp",
            "nawpe", "nawt", "no-thanks", "no thank", "no thankyou", "no thank u", "dont", "dnt", "no sir",
            "no maam", "no mam", "no man", "no way", "noway", "no wai", "no waii", "no thanks", "no thx",
            "no ty", "nope nope", "nah mate", "nah man", "nah dude", "nah fam", "nah bro", "no bueno",
            "nonono", "nononono", "nah uh", "nahuh", "nuh uh", "nuhuh", "no cap", "no shot", "no chance",
            "aint", "aint happening", "no happen", "no happening", "no happenin", "nah son", "nah dawg",
            "no dawg", "nope dawg", "nah bro dawg", "nuhuh dawg", "nope nope dawg", "no way dawg",
            "no wai dawg", "no chance dawg", "aint dawg", "aint happenin dawg", "no shot dawg",
            "nah fam dawg", "nah man dawg", "nah dude dawg", "no sir dawg", "no maam dawg", "nuh dawg",
            "nuuh dawg", "nah bruh", "nah bruh dawg", "no bruh", "no bro", "nah g", "nah chief", "nah boss",
            "no boss", "no cap dawg", "nope nah", "nah nah", "no nah", "nah nah nah", "nah bro nah",
            "no chance bro", "nah bro fr", "nah fr", "nah ong", "nah on god", "no fr", "no ong", "no bro fr",
            "no shot bro", "nope fam", "no fam", "nah homie", "no homie", "no dude", "no buddy", "no pal",
            "nah playa", "no playa", "no way bro", "no way fam", "no way dawg", "nah chill", "nah chill dawg",
            "nah chief dawg", "nah son dawg", "nah fr dawg", "no bro dawg", "nope bro dawg", "nah ong dawg",
            "nah ain't", "no ain't", "nah ain't dawg", "nuh uh dawg", "nah not", "nah not today",
            "no not today", "no thx dawg", "no thanks dawg", "nope thanks dawg", "nahhh dawg", "nahhh bro",
            "nahh fam", "nah fam fr", "nah bro frfr", "nah g dawg", "nahp", "nopppe", "nuhuhh", "nooooooope",
            "noooooope", "nahnope", "nahno", "noppity", "nooooo way", "nah frfr", "nah fr dawg", "no bro ong",
            "nah ain't bro", "nah no cap", "no cap bro", "no cap fr", "no cap ong", "nah cap", "nah cap dawg",
            "nah nah dawg", "nah bruh fr", "nah bro ong", "screw you"
            ));

    /**
     * checks if the input is a yes input
     */
    public boolean isYes(String input) {
        return stringYesInputs.contains(input.toLowerCase());
    }

    /**
     * checks if the input is a no input
     */
    public boolean isNo(String input) {
        return stringNoInputs.contains(input.toLowerCase());
    }

    /**
     * a much easier way to print string using just the print method
     *
     * @param obj what you want to print
     *            ex: strings.
     * @throws
     */
    public static void Print(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("provided arguement is supposed to be either a string, integer, or object");
        }
        System.out.println(obj);
    }

    /**
     * idk if there's a math for it but all it does is just multiples a number
     * by itself
     * Long - the integer you want to be factor (Ex: 2)
     * @throws
     */
    public static long factorial(long n) {

        if (n < 0) {
            throw new IllegalArgumentException("argument must be a positive integer");
        } else if (n == 0) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    /**
     * the reverse of factorial, takes a high number and counts down to its lowest form
     * by itself
     * Long - the integer you want to be unfactored (Ex: 4 = 2 and 2)
     * @
     */
    public static ArrayList divisors(int Int) {
        ArrayList factors = new ArrayList();
        for (int i = 1; i <= Math.sqrt(Int); i++) {
            if (Int % i == 0) {
                factors.add(i);
                if (i != Int / i) {
                    factors.add(Int / i);
                }
            }
        }
        Collections.sort(factors);
        return factors;
    }


    private static String fileReader(Object filename) throws IOException {
        String data = "";

        data = new String(Files.readAllBytes(Paths.get(filename.toString())));
        return data;
    }
    /**
     * all this does is get a file you want to put in and then reads it fully
     * its meant to work with the file reader
     * you must input a file path through any method
     *
     */
    public static String fileFinder() throws IOException {
        BufferedReader bufRed = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter file path: ");

        String path = bufRed.readLine();
        String data = null;
        try { data = fileReader(path); }
        catch (Exception e) {
            System.out.println("Error, file path may be wrong or access is denied" + "\nIncorrect path: " + e.getMessage());
        }

        return data;
    }
}
