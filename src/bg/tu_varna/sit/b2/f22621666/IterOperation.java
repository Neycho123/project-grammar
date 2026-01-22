package bg.tu_varna.sit.b2.f22621666;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class IterOperation implements Operation
{
    @Override
    public void execute(String[] args, Map<String, Grammar> grammars) {
        if (args.length == 1) {
            String id = args[0];
            if (grammars.containsKey(id)) {
                Grammar originalGrammar = grammars.get(id);
                List<String> originalRules = originalGrammar.getRules();
                List<String> iteratedRules = new ArrayList<>();

                for (int i = 0; i < originalRules.size(); i++) {
                    for (int j = 0; j <= i; j++) {
                        StringBuilder sb = new StringBuilder();
                        for (int k = 0; k < i; k++) {
                            sb.append(originalRules.get(k)).append(" ");
                        }
                        for (int k = i; k < originalRules.size(); k++) {
                            sb.append(originalRules.get(k)).append(" ");
                        }
                        iteratedRules.add(sb.toString().trim());
                    }
                }

                List<String> iteratedRulesList = new ArrayList<>(iteratedRules);
                Grammar iteratedGrammar = new Grammar(new ArrayList<>(iteratedRulesList), "S");
                String newId = generateUniqueId();
                grammars.put(newId, iteratedGrammar);
                System.out.println("Kleene star operation applied to grammar " + id +
                        ". Result saved with ID " + newId);
            } else {
                System.out.println("Grammar with ID " + id + " does not exist.");
            }
        } else {
            System.out.println("Invalid command format. Usage: iter <id>");
        }
    }
    private static String generateUniqueId()
    {
        return UUID.randomUUID().toString();
    }
}
