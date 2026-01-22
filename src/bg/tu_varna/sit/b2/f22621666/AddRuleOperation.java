package bg.tu_varna.sit.b2.f22621666;

import java.util.Arrays;
import java.util.Map;

public class AddRuleOperation implements Operation {
    @Override
    public void execute(String[] args, Map<String, Grammar> grammars) {
        if (args.length >= 2) {
            String id = args[0];
            String rule = String.join(" ", Arrays.copyOfRange(args, 1, args.length));
            if (grammars.containsKey(id)) {
                grammars.get(id).getRules().add(rule);
                System.out.println("Successfully added rule to grammar " + id);
            } else {
                System.out.println("Grammar with ID " + id + " does not exist.");
            }
        } else {
            System.out.println("Invalid command format. Usage: addRule <id> <rule>");
        }
    }
}
