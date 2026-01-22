package bg.tu_varna.sit.b2.f22621666;

import java.util.List;
import java.util.Map;

public class EmptyOperation implements Operation
{
    @Override
    public void execute(String[] args, Map<String, Grammar> grammars) {
        if (args.length == 1) {
            String id = args[0];
            if (grammars.containsKey(id)) {
                Grammar grammar = grammars.get(id);
                List<String> rules = grammar.getRules();

                boolean isEmpty = false;
                for (String rule : rules) {
                    if (rule.trim().isEmpty()) {
                        isEmpty = true;
                        break;
                    }
                }

                if (isEmpty) {
                    System.out.println("Grammar " + id + " generates the empty language.");
                } else {
                    System.out.println("Grammar " + id + " does not generate the empty language.");
                }
            } else {
                System.out.println("Grammar with ID " + id + " does not exist.");
            }
        } else {
            System.out.println("Invalid command format. Usage: empty <id>");
        }
    }
}

