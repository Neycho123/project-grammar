package bg.tu_varna.sit.b2.f22621666;

import java.util.List;
import java.util.Map;

public class PrintOperation implements Operation {
    @Override
    public void execute(String[] args, Map<String, Grammar> grammars) {
        if (args.length == 1) {
            String id = args[0];
            if (grammars.containsKey(id)) {
                Grammar grammar = grammars.get(id);
                System.out.println("Grammar " + id + ":");
                List<String> rules = grammar.getRules();
                for (int i = 0; i < rules.size(); i++) {
                    System.out.println((i + 1) + ". " + rules.get(i));
                }
            } else {
                System.out.println("Grammar with ID " + id + " does not exist.");
            }
        } else {
            System.out.println("Invalid command format. Usage: print <id>");
        }
    }
}
