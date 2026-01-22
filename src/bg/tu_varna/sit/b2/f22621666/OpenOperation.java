package bg.tu_varna.sit.b2.f22621666;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.Map;

public class OpenOperation implements Operation {
    private static final String SAVE_DIRECTORY = "saved_grammars/";

    @Override
    public void execute(String[] args, Map<String, Grammar> grammars) {
        if (args.length == 1) {
            String filename = args[0];
            try {
                FileInputStream fis = new FileInputStream(SAVE_DIRECTORY + filename);
                ObjectInputStream ois = new ObjectInputStream(fis);
                Grammar grammar = (Grammar) ois.readObject();
                ois.close();

                String id = GrammarManager.generateUniqueId();
                grammars.put(id, grammar);

                System.out.println("Successfully opened " + filename + " with ID " + id);
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Invalid command format. Usage: open <filename>");
        }
    }
}
