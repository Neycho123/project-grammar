package bg.tu_varna.sit.b2.f22621666;

import java.util.List;
import java.util.Map;

public class ChomskyOperation implements Operation {
    @Override
    public void execute(String[] args, Map<String, Grammar> grammars) {
        if (args.length == 1) {
            String id = args[0];
            if (grammars.containsKey(id)) {
                Grammar grammar = grammars.get(id);
                List<String> rules = grammar.getRules();
                boolean isChomsky = true;

                for (String rule : rules) {
                    String[] parts = rule.split("->");

                    if (parts.length != 2) {
                        isChomsky = false;
                        break;
                    }

                    String lhs = parts[0].trim();
                    String rhs = parts[1].trim();


                    if (lhs.length() != 1 || !Character.isUpperCase(lhs.charAt(0))) {
                        isChomsky = false;
                        break;
                    }

                    if (rhs.length() == 1) {

                        if (!Character.isLowerCase(rhs.charAt(0))) {
                            isChomsky = false;
                            break;
                        }
                    } else if (rhs.length() == 2) {

                        if (!(Character.isUpperCase(rhs.charAt(0)) && Character.isUpperCase(rhs.charAt(1)))) {
                            isChomsky = false;
                            break;
                        }
                    } else {
                        isChomsky = false;
                        break;
                    }
                }

                    if (isChomsky) {
                    System.out.println("Grammar " + id + " is in Chomsky normal form.");
                } else {
                    System.out.println("Grammar " + id + " is not in Chomsky normal form.");
                }
            } else {
                System.out.println("Grammar with ID " + id + " does not exist.");
            }
        } else {
            System.out.println("Invalid command format. Usage: chomsky <id>");
        }
    }
}
