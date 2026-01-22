package bg.tu_varna.sit.b2.f22621666;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CommandExecutor commandExecutor = new CommandExecutor();

        ArrayList<String> rules = new ArrayList<>(Arrays.asList("S -> AB", "A -> a", "B -> b"));
        GrammarManager.addGrammar("myGrammar", new Grammar(rules, "S"));

        ArrayList<String> rulesOther = new ArrayList<>(Arrays.asList("C -> DE", "D -> d", "E -> e"));
        GrammarManager.addGrammar("grammar1", new Grammar(rulesOther, "C"));

        System.out.println("Welcome to Grammar Manager!");
        while (true) {
            System.out.print("> ");
            String command = scanner.nextLine().trim();

            if (command.equalsIgnoreCase("exit")) {
                System.out.println("Exiting the program...");
                break;
            }

            commandExecutor.executeCommand(command);
        }

        scanner.close();
    }
}
