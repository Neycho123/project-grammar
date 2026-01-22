package bg.tu_varna.sit.b2.f22621666;

import java.util.*;

public class GrammarManager {

    private static final Map<String, Grammar> grammars = new HashMap<>();

    public static Map<String, Grammar> getGrammars() {
        return grammars;
    }

    public static void addGrammar(String name, Grammar grammar) {
        grammars.put(name, grammar);
    }

    public static String generateUniqueId() {
        return UUID.randomUUID().toString();
    }
}
