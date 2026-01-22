package bg.tu_varna.sit.b2.f22621666;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class UnionOperation implements Operation {
    @Override
    public void execute(String[] args, Map<String, Grammar> grammars) {
        if (args.length == 2) {
            String id1 = args[0];
            String id2 = args[1];
            if (grammars.containsKey(id1) && grammars.containsKey(id2)) {
                List<String> rules1 = grammars.get(id1).getRules();
                List<String> rules2 = grammars.get(id2).getRules();
                List<String> unionRules = new ArrayList<>(rules1);
                unionRules.addAll(rules2);
                String startSymbol = "S";
                Grammar unionGrammar = new Grammar(new ArrayList<>(unionRules), startSymbol);
                String newId = GrammarManager.generateUniqueId();
                grammars.put(newId, unionGrammar);
                System.out.println("Union of grammars " + id1 + " and " + id2 + " created with ID " + newId);
            } else {
                System.out.println("One or both of the grammars do not exist.");
            }
        } else {
            System.out.println("Invalid command format. Usage: union <id1> <id2>");
        }
    }
}
