package bg.tu_varna.sit.b2.f22621666;

import java.util.List;
import java.util.Map;

public class RemoveRuleOperation implements Operation {
    @Override
    public void execute(String[] args, Map<String, Grammar> grammars) {
        if (args.length == 2) {
            String id = args[0];
            int index = Integer.parseInt(args[1]);
            if (grammars.containsKey(id)) {
                List<String> rules = grammars.get(id).getRules();
                if (index >= 0 && index < rules.size()) {
                    rules.remove(index);
                    System.out.println("Successfully removed rule from grammar " + id);
                } else {
                    System.out.println("Invalid rule index.");
                }
            } else {
                System.out.println("Grammar with ID " + id + " does not exist.");
            }
        } else {
            System.out.println("Invalid command format. Usage: removeRule <id> <n>");
        }
    }
}
