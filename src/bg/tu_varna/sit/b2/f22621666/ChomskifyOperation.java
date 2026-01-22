    package bg.tu_varna.sit.b2.f22621666;


    import java.util.*;

    public class ChomskifyOperation implements Operation {
        private static char nextSymbol = 'A';

        private static String generateNewNonTerminal() {
            String nonTerminal = String.valueOf(nextSymbol);

            if (nextSymbol == 'Z') {
                nextSymbol = 'A';
            } else {
                nextSymbol++;
            }

            return nonTerminal;
        }

        private String generateNewStartSymbol() {
            Random random = new Random();
            return "S" + random.nextInt(1000);
        }

        @Override
        public void execute(String[] args, Map<String, Grammar> grammars) {
            if (args.length == 1) {
                String id = args[0];
                if (grammars.containsKey(id)) {
                    Grammar originalGrammar = grammars.get(id);
                    List<String> originalRules = originalGrammar.getRules();
                    String startSymbol = originalGrammar.getStartSymbol();

                    List<String> chomskyRules = convertToChomskyNormalForm(originalRules);


                    String newStartSymbol = generateNewStartSymbol();
                    chomskyRules.add(newStartSymbol + " -> " + startSymbol);


                    Grammar chomskyGrammar = new Grammar(new ArrayList<>(chomskyRules), newStartSymbol);
                    String newId = generateUniqueId();

                    grammars.put(newId, chomskyGrammar);

                    System.out.println("Grammar " + id + " successfully converted to Chomsky normal form. Result saved with ID " + newId);
                } else {
                    System.out.println("Grammar with ID " + id + " does not exist.");
                }
            } else {
                System.out.println("Invalid command format. Usage: chomskify <id>");
            }
        }

        private List<String> convertToChomskyNormalForm(List<String> originalRules) {
            List<String> chomskyRules = new ArrayList<>();
            Map<String, String> terminalToNonTerminal = new HashMap<>();

            for (String rule : originalRules) {
                String[] parts = rule.split("->");
                String lhs = parts[0].trim();
                String rhs = parts[1].trim();

                if (rhs.length() > 2) {
                    String currentSymbol = lhs;
                    for (int i = 0; i < rhs.length() - 2; i++) {
                        String newNonTerminal = generateNewNonTerminal();
                        chomskyRules.add(currentSymbol + " -> " + rhs.charAt(i) + newNonTerminal);
                        currentSymbol = newNonTerminal;
                    }
                    chomskyRules.add(currentSymbol + " -> " + rhs.substring(rhs.length() - 2));
                } else {
                    chomskyRules.add(rule);
                }
            }
            for (String rule : new ArrayList<>(chomskyRules)) {
                String[] parts = rule.split("->");
                String lhs = parts[0].trim();
                String rhs = parts[1].trim();

                if (rhs.length() == 1 && Character.isLowerCase(rhs.charAt(0))) {
                    if (!terminalToNonTerminal.containsKey(rhs)) {
                        String newNonTerminal = generateNewNonTerminal();
                        terminalToNonTerminal.put(rhs, newNonTerminal);
                        chomskyRules.add(newNonTerminal + " -> " + rhs);
                    }
                    chomskyRules.add(lhs + " -> " + terminalToNonTerminal.get(rhs));
                }
            }


            return chomskyRules;
        }


        private static String generateUniqueId() {
            return UUID.randomUUID().toString();
        }
    }
