package bg.tu_varna.sit.b2.f22621666;

import java.util.Arrays;
import java.util.Map;

public class CommandExecutor {

    public void executeCommand(String command) {
        String[] parts = command.split(" ");
        String operationName = parts[0];
        String[] operationArgs = Arrays.copyOfRange(parts, 1, parts.length);
        Map<String, Operation> operations = OperationRegistry.getOperations();
        if (operations.containsKey(operationName)) {
            operations.get(operationName).execute(operationArgs, GrammarManager.getGrammars());
        } else {
            System.out.println("Invalid command.");
        }
    }
}
