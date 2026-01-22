package bg.tu_varna.sit.b2.f22621666;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Map;

public class SaveOperation implements Operation {
    private static final String SAVE_DIRECTORY = "saved_grammars/";

    @Override
    public void execute(String[] args, Map<String, Grammar> grammars) {
        if (args.length == 2) {
            String id = args[0];
            String filename = args[1];
            if (grammars.containsKey(id)) {
                try {
                    File directory = new File(SAVE_DIRECTORY);
                    if (!directory.exists()) {
                        boolean created = directory.mkdirs();
                        if (!created) {
                            System.out.println("Failed to create directory " + SAVE_DIRECTORY);
                            return;
                        }
                    }

                    FileOutputStream fos = new FileOutputStream(SAVE_DIRECTORY + filename);
                    ObjectOutputStream oos = new ObjectOutputStream(fos);
                    oos.writeObject(grammars.get(id));
                    oos.close();
                    System.out.println("Successfully saved grammar " + id + " to file " + filename);
                } catch (IOException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            } else {
                System.out.println("Grammar with ID " + id + " does not exist.");
            }
        } else {
            System.out.println("Invalid command format. Usage: save <id> <filename>");
        }
    }
}
